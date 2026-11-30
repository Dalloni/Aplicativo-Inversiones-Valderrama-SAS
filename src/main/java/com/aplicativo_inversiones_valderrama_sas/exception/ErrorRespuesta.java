package com.aplicativo_inversiones_valderrama_sas.exception;

import java.time.LocalDateTime;
import java.util.List;

/** Cuerpo JSON uniforme para los errores de la API. */
public record ErrorRespuesta(
        LocalDateTime fecha,
        int estado,
        String error,
        String mensaje,
        List<String> detalles
) {
}
