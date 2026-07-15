package com.epsel.sig.model;

public class Empleado {
    private String idTrabajador;
    private String dni;
    private String nombres;
    private String apellidos;
    private String cargo;
    private String rol;
    private String usuario;
    private String contrasena;
    private String idArea;
    private String idCuadrilla;

    public Empleado() {
    }

    public Empleado(String idTrabajador, String dni, String nombres, String apellidos, String cargo,
                    String rol, String usuario, String contrasena, String idArea, String idCuadrilla) {
        this.idTrabajador = idTrabajador;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.rol = rol;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.idArea = idArea;
        this.idCuadrilla = idCuadrilla;
    }

    public String getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(String idTrabajador) {
        this.idTrabajador = idTrabajador;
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

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getIdArea() {
        return idArea;
    }

    public void setIdArea(String idArea) {
        this.idArea = idArea;
    }

    public String getIdCuadrilla() {
        return idCuadrilla;
    }

    public void setIdCuadrilla(String idCuadrilla) {
        this.idCuadrilla = idCuadrilla;
    }
}
