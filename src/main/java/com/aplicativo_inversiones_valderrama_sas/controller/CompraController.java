package com.aplicativo_inversiones_valderrama_sas.controller;

import com.aplicativo_inversiones_valderrama_sas.model.CompraIngresoRequest;
import com.aplicativo_inversiones_valderrama_sas.model.CompraIngresoResponse;
import com.aplicativo_inversiones_valderrama_sas.service.CompraService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @PostMapping("/ingreso-lote")
    public ResponseEntity<CompraIngresoResponse> registrarCompraEIngresoLote(
            @Valid @RequestBody CompraIngresoRequest datos) {
        CompraIngresoResponse respuesta = compraService.registrarCompraEIngresoLote(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }
}
