package com.biblioteca.dominio.valor;

import java.util.Objects;

/**
 * Objeto de valor ISBN (10 o 13 dígitos). Inmutable.
 */
public final class ISBN {
    private final String valor;

    private ISBN(String valor) {
        this.valor = valor;
    }

    public static ISBN crear(String crudo) {
        if (crudo == null) throw new IllegalArgumentException("ISBN no puede ser null");
        String normalizado = crudo.replaceAll("[-\\s]", "");
        if (!normalizado.matches("^\\d{10}(\\d{3})?$")) {
            throw new IllegalArgumentException("ISBN inválido: " + crudo);
        }
        return new ISBN(normalizado);
    }

    public String obtener() {
        return valor;
    }

    public boolean igualA(ISBN otro) {
        return otro != null && this.valor.equals(otro.valor);
    }

    @Override
    public String toString() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ISBN)) return false;
        ISBN isbn = (ISBN) o;
        return Objects.equals(valor, isbn.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}