package com.aplicativo_inversiones_valderrama_sas.model;

public class Cliente {
    private Integer idCliente;
    private String razonSocial;
    private String contacto;
    private String especialidad;
    private String email;
    private String direccion;
    private String ciudad;
    private String nit;
    private String queSeVende;
    private String telefono;

    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getQueSeVende() { return queSeVende; }
    public void setQueSeVende(String queSeVende) { this.queSeVende = queSeVende; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}