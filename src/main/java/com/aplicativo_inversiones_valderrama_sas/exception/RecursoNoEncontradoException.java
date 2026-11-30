package com.aplicativo_inversiones_valderrama_sas.exception;

/** El registro buscado (lote, precio, ubicación, saldo...) no existe. Se responde 404. */
public class RecursoNoEncontradoException extends RuntimeException {
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
