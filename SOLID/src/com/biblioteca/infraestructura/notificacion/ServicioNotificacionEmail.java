package com.biblioteca.infraestructura.notificacion;

import com.biblioteca.puertos.servicios.ServicioNotificacion;

/**
 * Implementación de notificación por consola (simula email).
 */
public class ServicioNotificacionEmail implements ServicioNotificacion {
    @Override
    public void enviar(String correoDestino, String asunto, String mensaje) {
        System.out.printf("[EMAIL SIMULADO] Para: %s | Asunto: %s | Mensaje: %s%n",
                correoDestino, asunto, mensaje);
    }
}