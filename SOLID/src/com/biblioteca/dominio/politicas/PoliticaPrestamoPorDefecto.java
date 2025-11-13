package com.biblioteca.dominio.politicas;

import com.biblioteca.dominio.CategoriaMiembro;

/**
 * Implementación por defecto de la política de préstamos.
 */
public class PoliticaPrestamoPorDefecto implements PoliticaPrestamo {
    @Override
    public int maximoPrestamosActivos(CategoriaMiembro categoria) {
        return switch (categoria) {
            case INFANTIL -> 2;
            case ESTUDIANTE -> 5;
            case ADULTO -> 10;
        };
    }

    @Override
    public int diasPrestamo(CategoriaMiembro categoria) {
        return switch (categoria) {
            case INFANTIL -> 7;
            case ESTUDIANTE -> 14;
            case ADULTO -> 21;
        };
    }
}