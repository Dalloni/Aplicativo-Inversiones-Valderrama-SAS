package com.aplicativo_inversiones_valderrama_sas.model.precio;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Nuevo precio publicado de un lote y datos para la auditoría. */
public record ActualizarPrecioRequest(
        @NotNull @Positive BigDecimal nuevoPrecioPublicado,
        @NotBlank @Size(max = 150) String responsable,
        String observacion
) {
}
