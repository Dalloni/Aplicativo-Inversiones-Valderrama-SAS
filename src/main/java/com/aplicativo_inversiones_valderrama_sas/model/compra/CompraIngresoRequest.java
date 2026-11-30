package com.aplicativo_inversiones_valderrama_sas.model.compra;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Datos necesarios para registrar una compra y recibir un lote en inventario. */
public record CompraIngresoRequest(
        @NotNull @Positive Integer idProveedor,
        BigDecimal total,
        String numeroFactura,
        @NotNull LocalDate fechaCompra,
        BigDecimal subtotal,
        BigDecimal descuento,
        BigDecimal impuestos,
        String observacion,

        @NotNull @Positive Integer idRepuesto,
        @NotNull @Positive Integer cantidadRecibida,
        @NotNull @Positive BigDecimal costoUnitarioSinIva,
        @NotNull @Positive BigDecimal costoUnitarioFactura,
        @NotNull Boolean ivaIncluido,

        @NotNull @Positive Integer idUbicacion
) {
}
