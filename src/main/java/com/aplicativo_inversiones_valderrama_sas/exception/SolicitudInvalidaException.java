package com.aplicativo_inversiones_valderrama_sas.exception;

/** La solicitud incumple una regla de negocio simple (datos incoherentes). Se responde 400. */
public class SolicitudInvalidaException extends RuntimeException {
    public SolicitudInvalidaException(String mensaje) {
        super(mensaje);
    }
}
