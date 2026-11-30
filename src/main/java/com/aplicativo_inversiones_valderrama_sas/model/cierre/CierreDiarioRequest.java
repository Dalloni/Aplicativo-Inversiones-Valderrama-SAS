package com.aplicativo_inversiones_valderrama_sas.model.cierre;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Datos del cierre diario. Si no se envían los nombres de archivo, se generan con la fecha. */
public record CierreDiarioRequest(
        @NotBlank @Size(max = 150) String responsable,
        String observacion,
        @Size(max = 255) String archivoExcel,
        @Size(max = 255) String archivoPdf
) {
}
