package com.aplicativo_inversiones_valderrama_sas.service.cierre;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aplicativo_inversiones_valderrama_sas.exception.ConflictoNegocioException;
import com.aplicativo_inversiones_valderrama_sas.model.cierre.CierreDiarioRequest;
import com.aplicativo_inversiones_valderrama_sas.model.cierre.CierreDiarioResponse;
import com.aplicativo_inversiones_valderrama_sas.repository.cierre.CierreRepository;

@Service
public class CierreService {

    private static final DateTimeFormatter FORMATO_ARCHIVO = DateTimeFormatter.ofPattern("yyyy_MM_dd");

    private final CierreRepository cierreRepository;

    public CierreService(CierreRepository cierreRepository) {
        this.cierreRepository = cierreRepository;
    }

    /**
     * Crea el registro en cierre_diario, traslada movimiento_dia a movimiento_historico asociándolo
     * al id_cierre y deja movimiento_dia vacío. Todo ocurre en una sola transacción.
     */
    @Transactional
    public CierreDiarioResponse ejecutarCierreDiario(CierreDiarioRequest datos) {
        if (cierreRepository.contarMovimientosDia() == 0) {
            throw new ConflictoNegocioException("No hay movimientos en movimiento_dia para cerrar.");
        }

        LocalDateTime ahora = LocalDateTime.now().withNano(0);
        String base = "cierre_" + ahora.format(FORMATO_ARCHIVO);
        String archivoExcel = esVacio(datos.archivoExcel()) ? base + ".xlsx" : datos.archivoExcel();
        String archivoPdf = esVacio(datos.archivoPdf()) ? base + ".pdf" : datos.archivoPdf();

        Integer idCierre = cierreRepository.insertarCierre(datos, archivoExcel, archivoPdf, ahora);
        int trasladados = cierreRepository.trasladarMovimientosAlHistorico(idCierre);

        return new CierreDiarioResponse(
                idCierre,
                ahora,
                datos.responsable(),
                archivoExcel,
                archivoPdf,
                trasladados
        );
    }

    private boolean esVacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
