package com.biblioteca.dominio;

import com.biblioteca.dominio.valor.ISBN;

/**
 * Entidad Libro: gestiona disponibilidad de copias y datos básicos.
 */
public class Libro {
    private final String id;
    private final ISBN isbn;
    private String titulo;
    private String autor;
    private final int copiasTotales;
    private int copiasDisponibles;

    public Libro(String id, ISBN isbn, String titulo, String autor, int copiasTotales, int copiasDisponibles) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id requerido");
        if (isbn == null) throw new IllegalArgumentException("isbn requerido");
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("titulo requerido");
        if (autor == null || autor.isBlank()) throw new IllegalArgumentException("autor requerido");
        if (copiasTotales < 0) throw new IllegalArgumentException("copiasTotales no puede ser negativo");
        if (copiasDisponibles < 0 || copiasDisponibles > copiasTotales)
            throw new IllegalArgumentException("copiasDisponibles inválido");
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.copiasTotales = copiasTotales;
        this.copiasDisponibles = copiasDisponibles;
    }

    public String getId() { return id; }
    public ISBN getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getCopiasTotales() { return copiasTotales; }
    public int getCopiasDisponibles() { return copiasDisponibles; }

    public boolean estaDisponible() {
        return copiasDisponibles > 0;
    }

    public void prestarUna() {
        if (!estaDisponible()) throw new IllegalStateException("No hay copias disponibles");
        copiasDisponibles -= 1;
    }

    public void devolverUna() {
        if (copiasDisponibles >= copiasTotales)
            throw new IllegalStateException("Se intentó devolver más copias que las totales");
        copiasDisponibles += 1;
    }

    @Override
    public String toString() {
        return "Libro{id='%s', isbn=%s, titulo='%s', autor='%s', totales=%d, disponibles=%d}"
                .formatted(id, isbn, titulo, autor, copiasTotales, copiasDisponibles);
    }
}