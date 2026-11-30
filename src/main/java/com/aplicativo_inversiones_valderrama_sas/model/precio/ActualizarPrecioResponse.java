package com.aplicativo_inversiones_valderrama_sas.model.precio;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Resultado de la actualización y del registro de auditoría creado. */
public record ActualizarPrecioResponse(
        Integer idPrecio,
        Integer idLote,
        BigDecimal precioAnterior,
        BigDecimal precioNuevo,
        Integer idHistorial,
        LocalDate fecha,
        String responsable
) {
}
