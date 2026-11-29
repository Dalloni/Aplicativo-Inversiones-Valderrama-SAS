package com.aplicativo_inversiones_valderrama_sas.model;

import java.math.BigDecimal;

public class InventarioUbicacionDTO {
    private int idSaldo;
    private int idRepuesto;
    private String nombreRepuesto;
    private int idLote;
    private Integer idCompra;
    private BigDecimal costoUnitarioSinIva;
    private BigDecimal costoUnitarioFactura;
    private boolean ivaIncluido;
    private int idUbicacion;
    private String piso;
    private String zona;
    private String estante;
    private String nivel;
    private int cantidadActual;

    public int getIdSaldo() { return idSaldo; }
    public void setIdSaldo(int idSaldo) { this.idSaldo = idSaldo; }

    public int getIdRepuesto() { return idRepuesto; }
    public void setIdRepuesto(int idRepuesto) { this.idRepuesto = idRepuesto; }

    public String getNombreRepuesto() { return nombreRepuesto; }
    public void setNombreRepuesto(String nombreRepuesto) { this.nombreRepuesto = nombreRepuesto; }

    public int getIdLote() { return idLote; }
    public void setIdLote(int idLote) { this.idLote = idLote; }

    public Integer getIdCompra() { return idCompra; }
    public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }

    public BigDecimal getCostoUnitarioSinIva() { return costoUnitarioSinIva; }
    public void setCostoUnitarioSinIva(BigDecimal costoUnitarioSinIva) { this.costoUnitarioSinIva = costoUnitarioSinIva; }

    public BigDecimal getCostoUnitarioFactura() { return costoUnitarioFactura; }
    public void setCostoUnitarioFactura(BigDecimal costoUnitarioFactura) { this.costoUnitarioFactura = costoUnitarioFactura; }

    public boolean isIvaIncluido() { return ivaIncluido; }
    public void setIvaIncluido(boolean ivaIncluido) { this.ivaIncluido = ivaIncluido; }

    public int getIdUbicacion() { return idUbicacion; }
    public void setIdUbicacion(int idUbicacion) { this.idUbicacion = idUbicacion; }

    public String getPiso() { return piso; }
    public void setPiso(String piso) { this.piso = piso; }

    public String getZona() { return zona; }
    public void setZona(String zona) { this.zona = zona; }

    public String getEstante() { return estante; }
    public void setEstante(String estante) { this.estante = estante; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public int getCantidadActual() { return cantidadActual; }
    public void setCantidadActual(int cantidadActual) { this.cantidadActual = cantidadActual; }
}