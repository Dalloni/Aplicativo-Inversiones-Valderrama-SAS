package com.aplicativo_inversiones_valderrama_sas.service.traslado;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aplicativo_inversiones_valderrama_sas.exception.RecursoNoEncontradoException;
import com.aplicativo_inversiones_valderrama_sas.exception.SolicitudInvalidaException;
import com.aplicativo_inversiones_valderrama_sas.exception.StockInsuficienteException;
import com.aplicativo_inversiones_valderrama_sas.model.traslado.TrasladoRequest;
import com.aplicativo_inversiones_valderrama_sas.model.traslado.TrasladoResponse;
import com.aplicativo_inversiones_valderrama_sas.repository.traslado.TrasladoRepository;
import com.aplicativo_inversiones_valderrama_sas.repository.traslado.TrasladoRepository.DatosLote;

@Service
public class TrasladoService {

    /** Tipos propios para no mezclar traslados con ventas o compras en los reportes. */
    static final String TRASLADO_SALIDA = "TRASLADO_SALIDA";
    static final String TRASLADO_ENTRADA = "TRASLADO_ENTRADA";

    private final TrasladoRepository trasladoRepository;

    public TrasladoService(TrasladoRepository trasladoRepository) {
        this.trasladoRepository = trasladoRepository;
    }

    /**
     * Resta el saldo de la ubicación origen, suma o crea el saldo en la ubicación destino y deja
     * dos registros en movimiento_dia (TRASLADO_SALIDA y TRASLADO_ENTRADA).
     * Cualquier fallo revierte las cuatro escrituras.
     */
    @Transactional
    public TrasladoResponse trasladar(TrasladoRequest datos) {
        if (datos.idUbicacionOrigen().equals(datos.idUbicacionDestino())) {
            throw new SolicitudInvalidaException("La ubicación de origen y la de destino deben ser distintas.");
        }

        DatosLote lote = trasladoRepository.buscarDatosLote(datos.idLote())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el lote " + datos.idLote() + "."));

        if (!trasladoRepository.existeUbicacion(datos.idUbicacionDestino())) {
            throw new RecursoNoEncontradoException(
                    "No existe la ubicación de destino " + datos.idUbicacionDestino() + ".");
        }

        Map<Integer, Integer> saldos = trasladoRepository.bloquearSaldos(
                datos.idLote(), datos.idUbicacionOrigen(), datos.idUbicacionDestino());

        int disponible = saldos.getOrDefault(datos.idUbicacionOrigen(), 0);
        if (disponible < datos.cantidad()) {
            throw new StockInsuficienteException(
                    "Stock insuficiente para trasladar el lote " + datos.idLote() + " desde la ubicación "
                            + datos.idUbicacionOrigen() + ". Disponible: " + disponible
                            + ", solicitado: " + datos.cantidad() + ".");
        }

        Integer saldoOrigen = trasladoRepository.restarSaldo(
                datos.idLote(), datos.idUbicacionOrigen(), datos.cantidad());
        Integer saldoDestino = trasladoRepository.sumarOCrearSaldo(
                datos.idLote(), datos.idUbicacionDestino(), datos.cantidad());

        LocalDate fecha = LocalDate.now();
        LocalTime hora = LocalTime.now().withNano(0);
        String detalle = "Traslado de ubicación " + datos.idUbicacionOrigen()
                + " a " + datos.idUbicacionDestino()
                + (datos.observacion() != null && !datos.observacion().isBlank() ? ". " + datos.observacion() : "");

        Integer idSalida = trasladoRepository.insertarMovimiento(
                datos.idLote(), datos.idUbicacionOrigen(), lote, datos.cantidad(),
                TRASLADO_SALIDA, datos.responsable(), detalle, fecha, hora);
        Integer idEntrada = trasladoRepository.insertarMovimiento(
                datos.idLote(), datos.idUbicacionDestino(), lote, datos.cantidad(),
                TRASLADO_ENTRADA, datos.responsable(), detalle, fecha, hora);

        return new TrasladoResponse(
                datos.idLote(),
                datos.idUbicacionOrigen(),
                datos.idUbicacionDestino(),
                datos.cantidad(),
                saldoOrigen,
                saldoDestino,
                idSalida,
                idEntrada
        );
    }
}
