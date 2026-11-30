package com.aplicativo_inversiones_valderrama_sas.model.movimiento;

import java.time.LocalDate;
import java.time.LocalTime;

/** Resultado del registro del movimiento y del saldo antes y después. */
public record MovimientoDiaResponse(
        Integer idMovimiento,
        String tipoMovimiento,
        Integer idLote,
        Integer idUbicacion,
        Integer cantidad,
        Integer saldoAnterior,
        Integer saldoActual,
        String nombreProductoSnapshot,
        LocalDate fecha,
        LocalTime hora
) {
}
