package com.biblioteca.dominio;

/**
 * Entidad Miembro: representa a un usuario registrado.
 */
public class Miembro {
    private final String id;
    private String nombre;
    private String correo;
    private CategoriaMiembro categoria;
    private boolean activo;

    public Miembro(String id, String nombre, String correo, CategoriaMiembro categoria, boolean activo) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id requerido");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre requerido");
        if (correo == null || correo.isBlank()) throw new IllegalArgumentException("correo requerido");
        if (categoria == null) throw new IllegalArgumentException("categoria requerida");
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.categoria = categoria;
        this.activo = activo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public CategoriaMiembro getCategoria() { return categoria; }
    public boolean isActivo() { return activo; }

    public void cambiarEstado(boolean nuevoEstado) {
        this.activo = nuevoEstado;
    }
}