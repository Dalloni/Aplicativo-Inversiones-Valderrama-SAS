package com.aplicativo_inversiones_valderrama_sas.exception;

/**
 * No hay unidades suficientes en saldo_lote_ubicacion para una salida o un traslado.
 * Al ser RuntimeException, @Transactional revierte toda la operación.
 */
public class StockInsuficienteException extends ConflictoNegocioException {
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
