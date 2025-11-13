package com.biblioteca.aplicacion;

import java.util.Date;

/**
 * DTO resultado de devolver libro.
 */
public record ResultadoDevolucion(String prestamoId, Date fechaDevolucion, int multaCentavos) { }