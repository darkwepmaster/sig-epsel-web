package com.epsel.sig.model;

public class Cuadrilla {
    private String idCuadrilla;
    private String nombre;
    private String zona;
    private String turno;
    private String estado;
    private int progreso;
    private String placaVehiculo;
    private String idTrabajadorLider;

    public Cuadrilla() {
    }

    public Cuadrilla(String idCuadrilla, String nombre, String zona, String turno, String estado,
                     int progreso, String placaVehiculo, String idTrabajadorLider) {
        this.idCuadrilla = idCuadrilla;
        this.nombre = nombre;
        this.zona = zona;
        this.turno = turno;
        this.estado = estado;
        this.progreso = progreso;
        this.placaVehiculo = placaVehiculo;
        this.idTrabajadorLider = idTrabajadorLider;
    }

    public String getIdCuadrilla() {
        return idCuadrilla;
    }

    public void setIdCuadrilla(String idCuadrilla) {
        this.idCuadrilla = idCuadrilla;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getProgreso() {
        return progreso;
    }

    public void setProgreso(int progreso) {
        this.progreso = progreso;
    }

    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public String getIdTrabajadorLider() {
        return idTrabajadorLider;
    }

    public void setIdTrabajadorLider(String idTrabajadorLider) {
        this.idTrabajadorLider = idTrabajadorLider;
    }
}
