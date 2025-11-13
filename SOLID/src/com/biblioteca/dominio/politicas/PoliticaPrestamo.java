package com.biblioteca.dominio.politicas;

import com.biblioteca.dominio.CategoriaMiembro;

/**
 * Política que define límites y duración de préstamos según categoría.
 */
public interface PoliticaPrestamo {
    int maximoPrestamosActivos(CategoriaMiembro categoria);
    int diasPrestamo(CategoriaMiembro categoria);
}