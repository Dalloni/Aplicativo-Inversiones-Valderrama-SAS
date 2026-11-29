package com.aplicativo_inversiones_valderrama_sas.model;

public class Proveedor {
    private Integer idProveedor;
    private String contacto;
    private String razonSocial;
    private String email;
    private String direccion;
    private String ciudad;
    private String nit;
    private String queVende;
    private String telefono;
    private String especialidad;

    public Integer getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Integer idProveedor) { this.idProveedor = idProveedor; }

    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getQueVende() { return queVende; }
    public void setQueVende(String queVende) { this.queVende = queVende; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
}