package com.biblioteca.dominio;

import com.biblioteca.dominio.valor.ISBN;

import java.util.Date;

/**
 * Entidad Prestamo: representa la relación temporal entre miembro y libro.
 */
public class Prestamo {
    private final String id;
    private final String miembroId;
    private final ISBN isbn;
    private final Date fechaPrestamo;
    private final Date fechaVencimiento;
    private Date fechaDevolucion;
    private int multaCobradaCentavos;

    public Prestamo(String id, String miembroId, ISBN isbn, Date fechaPrestamo, Date fechaVencimiento) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id requerido");
        if (miembroId == null || miembroId.isBlank()) throw new IllegalArgumentException("miembroId requerido");
        if (isbn == null) throw new IllegalArgumentException("isbn requerido");
        if (fechaPrestamo == null || fechaVencimiento == null)
            throw new IllegalArgumentException("fechas requeridas");
        this.id = id;
        this.miembroId = miembroId;
        this.isbn = isbn;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getId() { return id; }
    public String getMiembroId() { return miembroId; }
    public ISBN getIsbn() { return isbn; }
    public Date getFechaPrestamo() { return fechaPrestamo; }
    public Date getFechaVencimiento() { return fechaVencimiento; }
    public Date getFechaDevolucion() { return fechaDevolucion; }
    public int getMultaCobradaCentavos() { return multaCobradaCentavos; }

    public boolean estaActivo() {
        return fechaDevolucion == null;
    }

    public void devolver(Date fechaDevolucion, int multaCentavos) {
        if (!estaActivo()) throw new IllegalStateException("El préstamo ya está cerrado");
        if (fechaDevolucion == null) throw new IllegalArgumentException("fechaDevolucion requerida");
        this.fechaDevolucion = fechaDevolucion;
        this.multaCobradaCentavos = Math.max(0, multaCentavos);
    }
}