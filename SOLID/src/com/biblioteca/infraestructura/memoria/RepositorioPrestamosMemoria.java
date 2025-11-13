package com.biblioteca.infraestructura.memoria;

import com.biblioteca.dominio.Prestamo;
import com.biblioteca.dominio.valor.ISBN;
import com.biblioteca.puertos.repositorios.IRepositorioPrestamos;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Implementación en memoria del repositorio de préstamos.
 */
public class RepositorioPrestamosMemoria implements IRepositorioPrestamos {
    private final Map<String, Prestamo> porId = new ConcurrentHashMap<>();

    @Override
    public Optional<Prestamo> buscarPorId(String id) {
        return Optional.ofNullable(porId.get(id));
    }

    @Override
    public Optional<Prestamo> buscarActivoPorMiembroEIsbn(String miembroId, ISBN isbn) {
        for (Prestamo p : porId.values()) {
            if (p.getMiembroId().equals(miembroId)
                    && p.getIsbn().igualA(isbn)
                    && p.estaActivo()) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    @Override
    public int contarActivosPorMiembro(String miembroId) {
        int contador = 0;
        for (Prestamo p : porId.values()) {
            if (p.getMiembroId().equals(miembroId) && p.estaActivo()) contador++;
        }
        return contador;
    }

    @Override
    public void guardar(Prestamo prestamo) {
        porId.put(prestamo.getId(), prestamo);
    }

    @Override
    public void actualizar(Prestamo prestamo) {
        if (!porId.containsKey(prestamo.getId()))
            throw new IllegalArgumentException("Préstamo no existe");
        porId.put(prestamo.getId(), prestamo);
    }

    @Override
    public List<Prestamo> listarActivosPorMiembro(String miembroId) {
        List<Prestamo> activos = new ArrayList<>();
        for (Prestamo p : porId.values()) {
            if (p.getMiembroId().equals(miembroId) && p.estaActivo()) {
                activos.add(p);
            }
        }
        return activos;
    }
}