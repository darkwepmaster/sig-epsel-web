package com.epsel.sig.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Reclamo {
    private String numTicket;
    private String numSuministro;
    private LocalDateTime fechaHora;
    private String tipoAveria;
    private String descripcion;
    private String referencia;
    private String estado;
    private String prioridad;
    private String comentarioTecnico;
    private final List<TrazabilidadEvento> historial = new ArrayList<>();

    public Reclamo() {
    }

    public Reclamo(String numTicket, String numSuministro, LocalDateTime fechaHora, String tipoAveria,
                   String descripcion, String referencia, String estado, String prioridad) {
        this.numTicket = numTicket;
        this.numSuministro = numSuministro;
        this.fechaHora = fechaHora;
        this.tipoAveria = tipoAveria;
        this.descripcion = descripcion;
        this.referencia = referencia;
        this.estado = estado;
        this.prioridad = prioridad;
        this.comentarioTecnico = "";
    }

    public String getNumTicket() {
        return numTicket;
    }

    public void setNumTicket(String numTicket) {
        this.numTicket = numTicket;
    }

    public String getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(String numSuministro) {
        this.numSuministro = numSuministro;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getTipoAveria() {
        return tipoAveria;
    }

    public void setTipoAveria(String tipoAveria) {
        this.tipoAveria = tipoAveria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getComentarioTecnico() {
        return comentarioTecnico;
    }

    public void setComentarioTecnico(String comentarioTecnico) {
        this.comentarioTecnico = comentarioTecnico;
    }

    public List<TrazabilidadEvento> getHistorial() {
        return historial;
    }

    public void agregarEvento(String estado, String detalle, String actor) {
        historial.add(new TrazabilidadEvento(LocalDateTime.now(), estado, detalle, actor));
    }
}
