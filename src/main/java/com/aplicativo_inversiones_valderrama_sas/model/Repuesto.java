package com.aplicativo_inversiones_valderrama_sas.model;

public class Repuesto {
    private Integer idRepuesto;
    private Integer idCondicion;
    private Integer idSubcategoria;
    private Integer idMarca;
    private Integer idEstado;
    private Integer idUnidad;
    private String nombre;
    private Integer stockMinimo;
    private Integer stockMaximo;

    public Integer getIdRepuesto() { return idRepuesto; }
    public void setIdRepuesto(Integer idRepuesto) { this.idRepuesto = idRepuesto; }

    public Integer getIdCondicion() { return idCondicion; }
    public void setIdCondicion(Integer idCondicion) { this.idCondicion = idCondicion; }

    public Integer getIdSubcategoria() { return idSubcategoria; }
    public void setIdSubcategoria(Integer idSubcategoria) { this.idSubcategoria = idSubcategoria; }

    public Integer getIdMarca() { return idMarca; }
    public void setIdMarca(Integer idMarca) { this.idMarca = idMarca; }

    public Integer getIdEstado() { return idEstado; }
    public void setIdEstado(Integer idEstado) { this.idEstado = idEstado; }

    public Integer getIdUnidad() { return idUnidad; }
    public void setIdUnidad(Integer idUnidad) { this.idUnidad = idUnidad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(Integer stockMinimo) { this.idRepuesto = idRepuesto; this.stockMinimo = stockMinimo; }

    public Integer getStockMaximo() { return stockMaximo; }
    public void setStockMaximo(Integer stockMaximo) { this.idRepuesto = idRepuesto; this.stockMaximo = stockMaximo; }
}