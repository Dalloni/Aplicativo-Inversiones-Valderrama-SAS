package com.aplicativo_inversiones_valderrama_sas.exception;

/** La operación no se puede realizar por el estado actual de los datos. Se responde 409. */
public class ConflictoNegocioException extends RuntimeException {
    public ConflictoNegocioException(String mensaje) {
        super(mensaje);
    }
}
