package com.biblioteca.infraestructura.memoria;

import com.biblioteca.dominio.Libro;
import com.biblioteca.dominio.valor.ISBN;
import com.biblioteca.puertos.repositorios.IRepositorioLibros;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Implementación en memoria del repositorio de libros.
 */
public class RepositorioLibrosMemoria implements IRepositorioLibros {
    private final Map<String, Libro> porId = new ConcurrentHashMap<>();
    private final Map<String, Libro> porIsbn = new ConcurrentHashMap<>();

    @Override
    public Optional<Libro> buscarPorId(String id) {
        return Optional.ofNullable(porId.get(id));
    }

    @Override
    public Optional<Libro> buscarPorISBN(ISBN isbn) {
        return Optional.ofNullable(porIsbn.get(isbn.obtener()));
    }

    @Override
    public List<Libro> buscarPorTituloOAutor(String consulta) {
        String q = consulta == null ? "" : consulta.toLowerCase(Locale.ROOT);
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : porId.values()) {
            if (l.getTitulo().toLowerCase(Locale.ROOT).contains(q)
                    || l.getAutor().toLowerCase(Locale.ROOT).contains(q)) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    @Override
    public void guardar(Libro libro) {
        porId.put(libro.getId(), libro);
        porIsbn.put(libro.getIsbn().obtener(), libro);
    }

    @Override
    public List<Libro> listarTodos() {
        return new ArrayList<>(porId.values());
    }
}