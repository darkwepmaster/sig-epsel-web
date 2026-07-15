package com.epsel.sig.model;

import java.time.LocalDateTime;

public class TrazabilidadEvento {
    private LocalDateTime fechaHora;
    private String estado;
    private String detalle;
    private String actor;

    public TrazabilidadEvento() {
    }

    public TrazabilidadEvento(LocalDateTime fechaHora, String estado, String detalle, String actor) {
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.detalle = detalle;
        this.actor = actor;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }
}
