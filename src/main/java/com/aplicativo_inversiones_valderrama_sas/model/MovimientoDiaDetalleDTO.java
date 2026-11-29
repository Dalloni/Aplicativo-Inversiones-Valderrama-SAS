package com.aplicativo_inversiones_valderrama_sas.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;

public class MovimientoDiaDetalleDTO {
    private int idMovimiento;
    private Date fecha;
    private Time hora;
    private String tipoMovimiento;
    private int cantidad;
    private BigDecimal precioSinIva;
    private BigDecimal costoUnitarioMomentoSinIva;
    private String nombreProductoSnapshot;
    private String responsable;
    private String observacion;
    private int idRepuesto;
    private String nombreRepuesto;
    private int idLote;
    private int idUbicacion;
    private String piso;
    private String zona;
    private String estante;
    private String nivel;
    private Integer idCliente;
    private String clienteRazonSocial;
    private Integer idProveedor;
    private String proveedorRazonSocial;

    public int getIdMovimiento() { return idMovimiento; }
    public void setIdMovimiento(int idMovimiento) { this.idMovimiento = idMovimiento; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public Time getHora() { return hora; }
    public void setHora(Time hora) { this.hora = hora; }

    public String getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(String tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public BigDecimal getPrecioSinIva() { return precioSinIva; }
    public void setPrecioSinIva(BigDecimal precioSinIva) { this.precioSinIva = precioSinIva; }

    public BigDecimal getCostoUnitarioMomentoSinIva() { return costoUnitarioMomentoSinIva; }
    public void setCostoUnitarioMomentoSinIva(BigDecimal costoUnitarioMomentoSinIva) { this.costoUnitarioMomentoSinIva = costoUnitarioMomentoSinIva; }

    public String getNombreProductoSnapshot() { return nombreProductoSnapshot; }
    public void setNombreProductoSnapshot(String nombreProductoSnapshot) { this.nombreProductoSnapshot = nombreProductoSnapshot; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public int getIdRepuesto() { return idRepuesto; }
    public void setIdRepuesto(int idRepuesto) { this.idRepuesto = idRepuesto; }

    public String getNombreRepuesto() { return nombreRepuesto; }
    public void setNombreRepuesto(String nombreRepuesto) { this.nombreRepuesto = nombreRepuesto; }

    public int getIdLote() { return idLote; }
    public void setIdLote(int idLote) { this.idLote = idLote; }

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

    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public String getClienteRazonSocial() { return clienteRazonSocial; }
    public void setClienteRazonSocial(String clienteRazonSocial) { this.clienteRazonSocial = clienteRazonSocial; }

    public Integer getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Integer idProveedor) { this.idProveedor = idProveedor; }

    public String getProveedorRazonSocial() { return proveedorRazonSocial; }
    public void setProveedorRazonSocial(String proveedorRazonSocial) { this.proveedorRazonSocial = proveedorRazonSocial; }
}