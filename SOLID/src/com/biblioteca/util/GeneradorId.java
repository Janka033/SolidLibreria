package com.biblioteca.util;

import java.util.UUID;

/**
 * Generador sencillo de IDs (UUID).
 */
public final class GeneradorId {
    private GeneradorId() {}
    public static String nuevoId() {
        return UUID.randomUUID().toString();
    }
}