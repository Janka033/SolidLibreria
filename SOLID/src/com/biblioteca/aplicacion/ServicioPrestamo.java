package com.biblioteca.aplicacion;

import com.biblioteca.dominio.Libro;
import com.biblioteca.dominio.Prestamo;
import com.biblioteca.dominio.Miembro;
import com.biblioteca.dominio.politicas.PoliticaMulta;
import com.biblioteca.dominio.politicas.PoliticaPrestamo;
import com.biblioteca.dominio.valor.ISBN;
import com.biblioteca.puertos.repositorios.IRepositorioLibros;
import com.biblioteca.puertos.repositorios.IRepositorioPrestamos;
import com.biblioteca.puertos.repositorios.IRepositorioMiembros;
import com.biblioteca.puertos.servicios.ServicioNotificacion;

import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

/**
 * Caso de uso de préstamos y devoluciones.
 */
public class ServicioPrestamo {
    private final IRepositorioLibros repoLibros;
    private final IRepositorioMiembros repoMiembros;
    private final IRepositorioPrestamos repoPrestamos;
    private final PoliticaPrestamo politicaPrestamo;
    private final PoliticaMulta politicaMulta;
    private final ServicioNotificacion servicioNotificacion;

    public ServicioPrestamo(IRepositorioLibros repoLibros,
                            IRepositorioMiembros repoMiembros,
                            IRepositorioPrestamos repoPrestamos,
                            PoliticaPrestamo politicaPrestamo,
                            PoliticaMulta politicaMulta,
                            ServicioNotificacion servicioNotificacion) {
        this.repoLibros = repoLibros;
        this.repoMiembros = repoMiembros;
        this.repoPrestamos = repoPrestamos;
        this.politicaPrestamo = politicaPrestamo;
        this.politicaMulta = politicaMulta;
        this.servicioNotificacion = servicioNotificacion;
    }

    public ResultadoPrestamo prestarLibro(String miembroId, String isbnCrudo, Date ahora) {
        if (ahora == null) ahora = new Date();

        Miembro miembro = repoMiembros.buscarPorId(miembroId)
                .orElseThrow(() -> new IllegalArgumentException("Miembro no existe"));
        if (!miembro.isActivo()) throw new IllegalStateException("Miembro inactivo");

        ISBN isbn = ISBN.crear(isbnCrudo);
        Libro libro = repoLibros.buscarPorISBN(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Libro no existe"));

        if (!libro.estaDisponible()) throw new IllegalStateException("Libro sin copias disponibles");

        int activos = repoPrestamos.contarActivosPorMiembro(miembro.getId());
        int maximo = politicaPrestamo.maximoPrestamosActivos(miembro.getCategoria());
        if (activos >= maximo)
            throw new IllegalStateException("Límite de préstamos alcanzado (%d)".formatted(maximo));

        int dias = politicaPrestamo.diasPrestamo(miembro.getCategoria());
        Date fechaVencimiento = sumarDias(ahora, dias);

        libro.prestarUna();
        repoLibros.guardar(libro);

        Prestamo prestamo = new Prestamo(UUID.randomUUID().toString(), miembro.getId(), isbn, ahora, fechaVencimiento);
        repoPrestamos.guardar(prestamo);

        servicioNotificacion.enviar(
                miembro.getCorreo(),
                "Préstamo confirmado",
                "Has prestado \"%s\" (ISBN %s). Vence: %s."
                        .formatted(libro.getTitulo(), isbn, fechaVencimiento)
        );

        return new ResultadoPrestamo(prestamo.getId(), fechaVencimiento);
    }

    public ResultadoDevolucion devolverLibro(String miembroId, String isbnCrudo, Date fecha) {
        if (fecha == null) fecha = new Date();

        ISBN isbn = ISBN.crear(isbnCrudo);
        Miembro miembro = repoMiembros.buscarPorId(miembroId)
                .orElseThrow(() -> new IllegalArgumentException("Miembro no existe"));
        Libro libro = repoLibros.buscarPorISBN(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Libro no existe"));
        Prestamo prestamo = repoPrestamos.buscarActivoPorMiembroEIsbn(miembro.getId(), isbn)
                .orElseThrow(() -> new IllegalStateException("No existe préstamo activo para el miembro y libro"));

        int multaCentavos = politicaMulta.calcularMultaCentavos(prestamo.getFechaVencimiento(), fecha);
        prestamo.devolver(fecha, multaCentavos);

        libro.devolverUna();
        repoLibros.guardar(libro);
        repoPrestamos.actualizar(prestamo);

        servicioNotificacion.enviar(
                miembro.getCorreo(),
                "Devolución registrada",
                "Has devuelto \"%s\". Multa: $%.2f."
                        .formatted(libro.getTitulo(), multaCentavos / 100.0)
        );

        return new ResultadoDevolucion(prestamo.getId(), fecha, multaCentavos);
    }

    private static Date sumarDias(Date base, int dias) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(base);
        cal.add(Calendar.DAY_OF_YEAR, dias);
        return cal.getTime();
    }
}