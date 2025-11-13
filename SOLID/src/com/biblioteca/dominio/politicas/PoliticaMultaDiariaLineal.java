package com.biblioteca.dominio.politicas;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * Multa lineal: X centavos por día de atraso.
 */
public class PoliticaMultaDiariaLineal implements PoliticaMulta {
    private final int centavosPorDiaAtraso;

    public PoliticaMultaDiariaLineal(int centavosPorDiaAtraso) {
        if (centavosPorDiaAtraso < 0)
            throw new IllegalArgumentException("Valor negativo no permitido");
        this.centavosPorDiaAtraso = centavosPorDiaAtraso;
    }

    @Override
    public int calcularMultaCentavos(Date fechaVencimiento, Date fechaDevolucion) {
        long diffMs = fechaDevolucion.getTime() - fechaVencimiento.getTime();
        long diasAtraso = (long) Math.ceil(diffMs / (double) TimeUnit.DAYS.toMillis(1));
        if (diasAtraso <= 0) return 0;
        long total = diasAtraso * centavosPorDiaAtraso;
        return total > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) total;
    }
}
