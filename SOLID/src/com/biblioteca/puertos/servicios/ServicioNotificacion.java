package com.biblioteca.puertos.servicios;

/**
 * Servicio externo para notificaciones.
 */
public interface ServicioNotificacion {
    void enviar(String correoDestino, String asunto, String mensaje);
}