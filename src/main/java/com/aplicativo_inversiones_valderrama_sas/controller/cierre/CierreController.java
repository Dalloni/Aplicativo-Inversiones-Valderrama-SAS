package com.aplicativo_inversiones_valderrama_sas.controller.cierre;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.aplicativo_inversiones_valderrama_sas.model.cierre.CierreDiarioRequest;
import com.aplicativo_inversiones_valderrama_sas.model.cierre.CierreDiarioResponse;
import com.aplicativo_inversiones_valderrama_sas.service.cierre.CierreService;

@RestController
@RequestMapping("/cierres-diarios")
public class CierreController {

    private final CierreService cierreService;

    public CierreController(CierreService cierreService) {
        this.cierreService = cierreService;
    }

    @PostMapping
    public ResponseEntity<CierreDiarioResponse> ejecutarCierreDiario(
            @Valid @RequestBody CierreDiarioRequest datos) {
        CierreDiarioResponse respuesta = cierreService.ejecutarCierreDiario(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }
}
