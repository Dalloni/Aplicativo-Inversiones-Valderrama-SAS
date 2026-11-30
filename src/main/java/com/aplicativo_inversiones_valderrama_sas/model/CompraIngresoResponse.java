package com.aplicativo_inversiones_valderrama_sas.model;

/** Resultado del registro transaccional de compra, lote y saldo inicial. */
public record CompraIngresoResponse(
        Integer idCompra,
        Integer idLote,
        Integer idRepuesto,
        Integer idUbicacion,
        Integer cantidadIngresada,
        Integer saldoActual
) {
}
