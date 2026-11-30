package com.aplicativo_inversiones_valderrama_sas.model.cierre;

import java.time.LocalDateTime;

/** Resultado del cierre: id generado y cantidad de movimientos pasados al histórico. */
public record CierreDiarioResponse(
        Integer idCierre,
        LocalDateTime fechaHoraCierre,
        String responsable,
        String archivoExcel,
        String archivoPdf,
        Integer movimientosTrasladados
) {
}
