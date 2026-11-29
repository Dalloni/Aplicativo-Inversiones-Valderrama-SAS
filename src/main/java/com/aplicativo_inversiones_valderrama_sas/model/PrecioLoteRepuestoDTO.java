package com.aplicativo_inversiones_valderrama_sas.model;

import java.math.BigDecimal;

public class PrecioLoteRepuestoDTO {
    private int idPrecio;
    private int idLote;
    private Integer idCompra;
    private int idRepuesto;
    private String nombreRepuesto;
    private String marca;
    private BigDecimal costoUnitarioSinIva;
    private BigDecimal costoUnitarioFactura;
    private BigDecimal utilidadPorcentaje;
    private BigDecimal precioMercado;
    private BigDecimal precioPublicadoManual;
    private BigDecimal precioMinimoManual;
    private boolean ivaIncluido;
    private String observaciones;

    public int getIdPrecio() { return idPrecio; }
    public void setIdPrecio(int idPrecio) { this.idPrecio = idPrecio; }

    public int getIdLote() { return idLote; }
    public void setIdLote(int idLote) { this.idLote = idLote; }

    public Integer getIdCompra() { return idCompra; }
    public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }

    public int getIdRepuesto() { return idRepuesto; }
    public void setIdRepuesto(int idRepuesto) { this.idRepuesto = idRepuesto; }

    public String getNombreRepuesto() { return nombreRepuesto; }
    public void setNombreRepuesto(String nombreRepuesto) { this.nombreRepuesto = nombreRepuesto; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public BigDecimal getCostoUnitarioSinIva() { return costoUnitarioSinIva; }
    public void setCostoUnitarioSinIva(BigDecimal costoUnitarioSinIva) { this.costoUnitarioSinIva = costoUnitarioSinIva; }

    public BigDecimal getCostoUnitarioFactura() { return costoUnitarioFactura; }
    public void setCostoUnitarioFactura(BigDecimal costoUnitarioFactura) { this.costoUnitarioFactura = costoUnitarioFactura; }

    public BigDecimal getUtilidadPorcentaje() { return utilidadPorcentaje; }
    public void setUtilidadPorcentaje(BigDecimal utilidadPorcentaje) { this.utilidadPorcentaje = utilidadPorcentaje; }

    public BigDecimal getPrecioMercado() { return precioMercado; }
    public void setPrecioMercado(BigDecimal precioMercado) { this.precioMercado = precioMercado; }

    public BigDecimal getPrecioPublicadoManual() { return precioPublicadoManual; }
    public void setPrecioPublicadoManual(BigDecimal precioPublicadoManual) { this.precioPublicadoManual = precioPublicadoManual; }

    public BigDecimal getPrecioMinimoManual() { return precioMinimoManual; }
    public void setPrecioMinimoManual(BigDecimal precioMinimoManual) { this.precioMinimoManual = precioMinimoManual; }

    public boolean isIvaIncluido() { return ivaIncluido; }
    public void setIvaIncluido(boolean ivaIncluido) { this.ivaIncluido = ivaIncluido; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
