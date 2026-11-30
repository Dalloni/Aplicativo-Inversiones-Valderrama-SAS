package com.aplicativo_inversiones_valderrama_sas.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.aplicativo_inversiones_valderrama_sas.model.MovimientoDiaRequest;
import com.aplicativo_inversiones_valderrama_sas.model.MovimientoDiaResponse;
import com.aplicativo_inversiones_valderrama_sas.service.MovimientoService;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping
    public ResponseEntity<MovimientoDiaResponse> registrarMovimiento(
            @Valid @RequestBody MovimientoDiaRequest datos) {
        MovimientoDiaResponse respuesta = movimientoService.registrarMovimiento(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }
}
