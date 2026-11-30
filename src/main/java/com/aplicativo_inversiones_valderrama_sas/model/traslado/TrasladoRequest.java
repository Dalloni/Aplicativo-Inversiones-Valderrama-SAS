package com.aplicativo_inversiones_valderrama_sas.model.traslado;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Datos para trasladar unidades de un lote entre dos ubicaciones. */
public record TrasladoRequest(
        @NotNull @Positive Integer idLote,
        @NotNull @Positive Integer idUbicacionOrigen,
        @NotNull @Positive Integer idUbicacionDestino,
        @NotNull @Positive Integer cantidad,
        @NotBlank @Size(max = 150) String responsable,
        String observacion
) {
}
