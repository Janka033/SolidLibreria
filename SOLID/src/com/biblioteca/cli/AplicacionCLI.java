package com.biblioteca.cli;

import com.biblioteca.aplicacion.ResultadoDevolucion;
import com.biblioteca.aplicacion.ResultadoPrestamo;
import com.biblioteca.aplicacion.ServicioCatalogo;
import com.biblioteca.aplicacion.ServicioPrestamo;
import com.biblioteca.dominio.Libro;
import com.biblioteca.dominio.Miembro;
import com.biblioteca.dominio.CategoriaMiembro;
import com.biblioteca.dominio.Prestamo;
import com.biblioteca.dominio.politicas.PoliticaMultaDiariaLineal;
import com.biblioteca.dominio.politicas.PoliticaPrestamoPorDefecto;
import com.biblioteca.dominio.valor.ISBN;
import com.biblioteca.infraestructura.memoria.RepositorioLibrosMemoria;
import com.biblioteca.infraestructura.memoria.RepositorioMiembrosMemoria;
import com.biblioteca.infraestructura.memoria.RepositorioPrestamosMemoria;
import com.biblioteca.infraestructura.notificacion.ServicioNotificacionEmail;
import com.biblioteca.util.GeneradorId;

import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AplicacionCLI {

    private final MenuConsola menu = new MenuConsola();

    private final RepositorioLibrosMemoria repoLibros = new RepositorioLibrosMemoria();
    private final RepositorioMiembrosMemoria repoMiembros = new RepositorioMiembrosMemoria();
    private final RepositorioPrestamosMemoria repoPrestamos = new RepositorioPrestamosMemoria();
    private final ServicioCatalogo servicioCatalogo = new ServicioCatalogo(repoLibros);
    private final ServicioPrestamo servicioPrestamo = new ServicioPrestamo(
            repoLibros,
            repoMiembros,
            repoPrestamos,
            new PoliticaPrestamoPorDefecto(),
            new PoliticaMultaDiariaLineal(100), // $1 por día de atraso
            new ServicioNotificacionEmail()
    );

    public void ejecutar() {
        boolean seguir = true;
        while (seguir) {
            int opcion = menu.mostrarYLeerOpcion();
            try {
                switch (opcion) {
                    case 1 -> registrarLibro();
                    case 2 -> registrarMiembro();
                    case 3 -> listarCatalogo();
                    case 4 -> buscarLibros();
                    case 5 -> prestarLibro();
                    case 6 -> devolverLibro();
                    case 7 -> verPrestamosActivos();
                    case 8 -> {
                        seguir = false;
                        System.out.println("Saliendo...");
                    }
                    default -> System.out.println("Opción inválida");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    private void registrarLibro() {
        String titulo = menu.leerLinea("Título");
        String autor = menu.leerLinea("Autor");
        String isbnCrudo = menu.leerLinea("ISBN (10 ó 13 dígitos)");
        String totalCrudo = menu.leerLinea("Total de copias");
        int total = parsearEnteroPositivo(totalCrudo, "Total de copias inválido");
        ISBN isbn = ISBN.crear(isbnCrudo);
        Libro libro = new Libro(GeneradorId.nuevoId(), isbn, titulo, autor, total, total);
        servicioCatalogo.registrarLibro(libro);
        System.out.println("Libro registrado: " + libro);
    }

    private void registrarMiembro() {
        String nombre = menu.leerLinea("Nombre");
        String correo = menu.leerLinea("Correo");
        String categoriaCrudo = menu.leerLinea("Categoría (ADULTO/ESTUDIANTE/INFANTIL)");
        CategoriaMiembro categoria = parsearCategoria(categoriaCrudo);
        Miembro miembro = new Miembro(GeneradorId.nuevoId(), nombre, correo, categoria, true);
        repoMiembros.guardar(miembro);
        System.out.println("Miembro registrado con ID: " + miembro.getId());
    }

    private void listarCatalogo() {
        System.out.println("Catálogo:");
        servicioCatalogo.listar().forEach(System.out::println);
    }

    private void buscarLibros() {
        String consulta = menu.leerLinea("Búsqueda");
        var lista = servicioCatalogo.buscar(consulta);
        if (lista.isEmpty()) {
            System.out.println("Sin resultados");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private void prestarLibro() {
        String miembroId = menu.leerLinea("ID Miembro");
        String isbnCrudo = menu.leerLinea("ISBN");
        ResultadoPrestamo resultado = servicioPrestamo.prestarLibro(miembroId, isbnCrudo, new Date());
        System.out.println("Préstamo realizado. ID=" + resultado.prestamoId()
                + " vence=" + resultado.fechaVencimiento());
    }

    private void devolverLibro() {
        String miembroId = menu.leerLinea("ID Miembro");
        String isbnCrudo = menu.leerLinea("ISBN");
        ResultadoDevolucion resultado = servicioPrestamo.devolverLibro(miembroId, isbnCrudo, new Date());
        System.out.printf("Devolución realizada. ID=%s multa=$%.2f%n",
                resultado.prestamoId(), resultado.multaCentavos() / 100.0);
    }

    private void verPrestamosActivos() {
        String miembroId = menu.leerLinea("ID Miembro");
        List<Prestamo> activos = repoPrestamos.listarActivosPorMiembro(miembroId);
        if (activos.isEmpty()) {
            System.out.println("No hay préstamos activos.");
        } else {
            for (Prestamo p : activos) {
                System.out.printf("Prestamo{id=%s, isbn=%s, vence=%s}%n",
                        p.getId(), p.getIsbn(), p.getFechaVencimiento());
            }
        }
    }

    private int parsearEnteroPositivo(String crudo, String mensajeError) {
        try {
            int valor = Integer.parseInt(crudo.trim());
            if (valor <= 0) throw new IllegalArgumentException(mensajeError);
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private CategoriaMiembro parsearCategoria(String crudo) {
        try {
            return CategoriaMiembro.valueOf(crudo.trim().toUpperCase(Locale.ROOT));
        } catch (Exception e) {
            throw new IllegalArgumentException("Categoría inválida (use ADULTO/ESTUDIANTE/INFANTIL)");
        }
    }
}