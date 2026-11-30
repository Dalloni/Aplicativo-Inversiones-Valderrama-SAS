package com.aplicativo_inversiones_valderrama_sas.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.aplicativo_inversiones_valderrama_sas.model.ActualizarPrecioRequest;
import com.aplicativo_inversiones_valderrama_sas.model.ActualizarPrecioResponse;
import com.aplicativo_inversiones_valderrama_sas.service.PrecioService;

@RestController
@RequestMapping("/precios")
public class PrecioController {

    private final PrecioService precioService;

    public PrecioController(PrecioService precioService) {
        this.precioService = precioService;
    }

    @PutMapping("/lotes/{idLote}")
    public ActualizarPrecioResponse actualizarPrecio(
            @PathVariable Integer idLote,
            @Valid @RequestBody ActualizarPrecioRequest datos) {
        return precioService.actualizarPrecio(idLote, datos);
    }
}
