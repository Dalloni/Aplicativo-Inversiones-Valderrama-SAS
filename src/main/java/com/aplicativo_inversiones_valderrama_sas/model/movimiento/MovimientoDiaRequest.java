package com.aplicativo_inversiones_valderrama_sas.model.movimiento;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * Datos para registrar un movimiento de entrada o salida del día.
 * ENTRADA requiere idProveedor; SALIDA requiere idCliente.
 * La fecha, la hora, el costo y el nombre del producto los calcula el servidor.
 */
public record MovimientoDiaRequest(
        Integer idCliente,
        Integer idProveedor,
        @NotNull @Positive Integer idLote,
        @NotNull @Positive Integer idUbicacion,
        @NotBlank @Pattern(regexp = "ENTRADA|SALIDA", message = "debe ser ENTRADA o SALIDA") String tipoMovimiento,
        @NotNull @Positive Integer cantidad,
        @PositiveOrZero BigDecimal precioSinIva,
        @NotBlank @Size(max = 150) String responsable,
        String observacion
) {
}
