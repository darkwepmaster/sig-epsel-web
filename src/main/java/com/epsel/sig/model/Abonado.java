package com.epsel.sig.model;

public class Abonado {
    private String numSuministro;
    private String dni;
    private String nombres;
    private String apellidos;
    private String direccion;
    private String telefono;
    private String correo;
    private String zona;
    private String coordenadas;
    private String estadoServicio;

    public Abonado() {
    }

    public Abonado(String numSuministro, String dni, String nombres, String apellidos, String direccion,
                   String telefono, String correo, String zona, String coordenadas, String estadoServicio) {
        this.numSuministro = numSuministro;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.zona = zona;
        this.coordenadas = coordenadas;
        this.estadoServicio = estadoServicio;
    }

    public String getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(String numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombreCompleto() {
        return (nombres + " " + apellidos).trim();
    }

    public String getNombreRazonSocial() {
        return getNombreCompleto();
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombres = nombreRazonSocial;
        this.apellidos = "";
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getCoordenadas() {
        return coordenadas;
    }

    public void setCoordenadas(String coordenadas) {
        this.coordenadas = coordenadas;
    }

    public String getEstadoServicio() {
        return estadoServicio;
    }

    public void setEstadoServicio(String estadoServicio) {
        this.estadoServicio = estadoServicio;
    }
}
