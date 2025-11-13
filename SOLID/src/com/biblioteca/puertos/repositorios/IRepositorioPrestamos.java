package com.biblioteca.puertos.repositorios;
import com.biblioteca.dominio.Prestamo;
import com.biblioteca.dominio.valor.ISBN;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de acceso a préstamos.
 */
public interface IRepositorioPrestamos {
    Optional<Prestamo> buscarPorId(String id);
    Optional<Prestamo> buscarActivoPorMiembroEIsbn(String miembroId, ISBN isbn);
    int contarActivosPorMiembro(String miembroId);
    void guardar(Prestamo prestamo);
    void actualizar(Prestamo prestamo);
    List<Prestamo> listarActivosPorMiembro(String miembroId);
}