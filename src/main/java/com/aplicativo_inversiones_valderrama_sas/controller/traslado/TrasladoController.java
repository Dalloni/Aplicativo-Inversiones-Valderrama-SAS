package com.aplicativo_inversiones_valderrama_sas.controller.traslado;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.aplicativo_inversiones_valderrama_sas.model.traslado.TrasladoRequest;
import com.aplicativo_inversiones_valderrama_sas.model.traslado.TrasladoResponse;
import com.aplicativo_inversiones_valderrama_sas.service.traslado.TrasladoService;

@RestController
@RequestMapping("/traslados")
public class TrasladoController {

    private final TrasladoService trasladoService;

    public TrasladoController(TrasladoService trasladoService) {
        this.trasladoService = trasladoService;
    }

    @PostMapping
    public ResponseEntity<TrasladoResponse> trasladar(@Valid @RequestBody TrasladoRequest datos) {
        TrasladoResponse respuesta = trasladoService.trasladar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }
}
