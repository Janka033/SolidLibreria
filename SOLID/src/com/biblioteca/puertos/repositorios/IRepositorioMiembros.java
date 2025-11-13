package com.biblioteca.puertos.repositorios;

import com.biblioteca.dominio.Miembro;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de acceso a miembros.
 */
public interface IRepositorioMiembros {
    Optional<Miembro> buscarPorId(String id);
    void guardar(Miembro miembro);
    List<Miembro> listarTodos();
}