package com.aplicativo_inversiones_valderrama_sas.model;

public class Repuesto {
    private int idRepuesto;
    private int idCondicion;
    private int idSubcategoria;
    private int idMarca;
    private int idEstado;
    private int idUnidad;
    private String nombre;
    private int stockMinimo;
    private int stockMaximo;

    // Getters y Setters
    public int getIdRepuesto() { return idRepuesto; }
    public void setIdRepuesto(int idRepuesto) { this.idRepuesto = idRepuesto; }

    public int getIdCondicion() { return idCondicion; }
    public void setIdCondicion(int idCondicion) { this.idCondicion = idCondicion; }

    public int getIdSubcategoria() { return idSubcategoria; }
    public void setIdSubcategoria(int idSubcategoria) { this.idSubcategoria = idSubcategoria; }

    public int getIdMarca() { return idMarca; }
    public void setIdMarca(int idMarca) { this.idMarca = idMarca; }

    public int getIdEstado() { return idEstado; }
    public void setIdEstado(int idEstado) { this.idEstado = idEstado; }

    public int getIdUnidad() { return idUnidad; }
    public void setIdUnidad(int idUnidad) { this.idUnidad = idUnidad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }

    public int getStockMaximo() { return stockMaximo; }
    public void setStockMaximo(int stockMaximo) { this.stockMaximo = stockMaximo; }
}