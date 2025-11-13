package com.biblioteca.dominio.politicas;

import java.util.Date;

/**
 * Política de cálculo de multa.
 */
public interface PoliticaMulta {
    int calcularMultaCentavos(Date fechaVencimiento, Date fechaDevolucion);
}