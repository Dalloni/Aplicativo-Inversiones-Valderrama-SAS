package com.aplicativo_inversiones_valderrama_sas.model.traslado;

/** Resultado del traslado: saldos finales y ids de los dos movimientos registrados. */
public record TrasladoResponse(
        Integer idLote,
        Integer idUbicacionOrigen,
        Integer idUbicacionDestino,
        Integer cantidadTrasladada,
        Integer saldoOrigen,
        Integer saldoDestino,
        Integer idMovimientoSalida,
        Integer idMovimientoEntrada
) {
}
