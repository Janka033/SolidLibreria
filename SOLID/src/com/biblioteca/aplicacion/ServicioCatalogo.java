package com.biblioteca.aplicacion;

import com.biblioteca.dominio.Libro;
import com.biblioteca.dominio.valor.ISBN;
import com.biblioteca.puertos.repositorios.IRepositorioLibros;

import java.util.List;
import java.util.Optional;

/**
 * Caso de uso relacionado con el catálogo de libros.
 */
public class ServicioCatalogo {
    private final IRepositorioLibros repositorioLibros;

    public ServicioCatalogo(IRepositorioLibros repositorioLibros) {
        this.repositorioLibros = repositorioLibros;
    }

    public void registrarLibro(Libro libro) {
        Optional<Libro> existente = repositorioLibros.buscarPorISBN(libro.getIsbn());
        if (existente.isPresent()) {
            throw new IllegalStateException("Ya existe un libro con ese ISBN");
        }
        repositorioLibros.guardar(libro);
    }

    public Optional<Libro> buscarPorISBN(String isbnCrudo) {
        return repositorioLibros.buscarPorISBN(ISBN.crear(isbnCrudo));
    }

    public List<Libro> buscar(String consulta) {
        return repositorioLibros.buscarPorTituloOAutor(consulta == null ? "" : consulta.trim());
    }

    public List<Libro> listar() {
        return repositorioLibros.listarTodos();
    }
}
