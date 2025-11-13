package com.biblioteca.infraestructura.memoria;

import com.biblioteca.dominio.Miembro;
import com.biblioteca.puertos.repositorios.IRepositorioMiembros;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Implementación en memoria del repositorio de miembros.
 */
public class RepositorioMiembrosMemoria implements IRepositorioMiembros {
    private final Map<String, Miembro> porId = new ConcurrentHashMap<>();

    @Override
    public Optional<Miembro> buscarPorId(String id) {
        return Optional.ofNullable(porId.get(id));
    }

    @Override
    public void guardar(Miembro miembro) {
        porId.put(miembro.getId(), miembro);
    }

    @Override
    public List<Miembro> listarTodos() {
        return new ArrayList<>(porId.values());
    }
}