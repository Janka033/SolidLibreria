package com.biblioteca.aplicacion;

import java.util.Date;

/**
 * DTO resultado de prestar libro.
 */
public record ResultadoPrestamo(String prestamoId, Date fechaVencimiento) { }