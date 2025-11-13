package com.biblioteca.puertos.repositorios;

import com.biblioteca.dominio.Libro;
import com.biblioteca.dominio.valor.ISBN;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de acceso a libros.
 */
public interface IRepositorioLibros {
    Optional<Libro> buscarPorId(String id);
    Optional<Libro> buscarPorISBN(ISBN isbn);
    List<Libro> buscarPorTituloOAutor(String consulta);
    void guardar(Libro libro);
    List<Libro> listarTodos();
}