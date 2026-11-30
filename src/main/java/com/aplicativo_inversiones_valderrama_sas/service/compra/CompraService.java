package com.aplicativo_inversiones_valderrama_sas.service.compra;

import com.aplicativo_inversiones_valderrama_sas.model.compra.CompraIngresoRequest;
import com.aplicativo_inversiones_valderrama_sas.model.compra.CompraIngresoResponse;
import com.aplicativo_inversiones_valderrama_sas.repository.compra.CompraRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompraService {

    private final CompraRepository compraRepository;

    public CompraService(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    /**
     * Registra la compra, crea su lote y registra el saldo inicial.
     * Si cualquiera de las tres operaciones falla, Spring revierte todas.
     */
    @Transactional
    public CompraIngresoResponse registrarCompraEIngresoLote(CompraIngresoRequest datos) {
        Integer idCompra = compraRepository.insertarCompra(datos);
        Integer idLote = compraRepository.insertarLote(idCompra, datos);
        Integer saldoActual = compraRepository.crearOSumarSaldo(idLote, datos);

        return new CompraIngresoResponse(
                idCompra,
                idLote,
                datos.idRepuesto(),
                datos.idUbicacion(),
                datos.cantidadRecibida(),
                saldoActual
        );
    }
}
