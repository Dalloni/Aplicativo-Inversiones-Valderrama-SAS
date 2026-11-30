package com.aplicativo_inversiones_valderrama_sas.service.precio;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aplicativo_inversiones_valderrama_sas.exception.RecursoNoEncontradoException;
import com.aplicativo_inversiones_valderrama_sas.exception.SolicitudInvalidaException;
import com.aplicativo_inversiones_valderrama_sas.model.precio.ActualizarPrecioRequest;
import com.aplicativo_inversiones_valderrama_sas.model.precio.ActualizarPrecioResponse;
import com.aplicativo_inversiones_valderrama_sas.repository.precio.PrecioRepository;
import com.aplicativo_inversiones_valderrama_sas.repository.precio.PrecioRepository.PrecioActual;

@Service
public class PrecioService {

    private final PrecioRepository precioRepository;

    public PrecioService(PrecioRepository precioRepository) {
        this.precioRepository = precioRepository;
    }

    /**
     * Actualiza precio_manual y guarda en la misma transacción el registro de auditoría en
     * historial_precio (precio anterior, precio nuevo, responsable y fecha).
     * Si falla el historial, el cambio de precio también se revierte.
     */
    @Transactional
    public ActualizarPrecioResponse actualizarPrecio(Integer idLote, ActualizarPrecioRequest datos) {
        PrecioActual actual = precioRepository.bloquearPrecioPorLote(idLote)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "El lote " + idLote + " no tiene un precio registrado en precio_manual."));

        if (actual.precioPublicado().compareTo(datos.nuevoPrecioPublicado()) == 0) {
            throw new SolicitudInvalidaException(
                    "El nuevo precio es igual al precio publicado actual (" + actual.precioPublicado() + ").");
        }

        LocalDate fecha = LocalDate.now();

        precioRepository.actualizarPrecioPublicado(actual.idPrecio(), datos.nuevoPrecioPublicado());
        Integer idHistorial = precioRepository.insertarHistorial(
                actual.idPrecio(), fecha, actual.precioPublicado(), datos);

        return new ActualizarPrecioResponse(
                actual.idPrecio(),
                idLote,
                actual.precioPublicado(),
                datos.nuevoPrecioPublicado(),
                idHistorial,
                fecha,
                datos.responsable()
        );
    }
}
