package com.epsel.sig.model;

import java.time.LocalDateTime;

public class OrdenTrabajo {
    private String numOT;
    private String numTicket;
    private String idCuadrilla;
    private LocalDateTime fechaEmision;
    private String prioridad;
    private String estadoOT;
    private String comentarios;
    private String coordenadas;
    private String archivoActa;
    private String informeTecnico;
    private String firmaDigital;
    private boolean conformidad;

    public OrdenTrabajo() {
    }

    public OrdenTrabajo(String numOT, String numTicket, String idCuadrilla, LocalDateTime fechaEmision,
                        String prioridad, String estadoOT, String comentarios, String coordenadas) {
        this.numOT = numOT;
        this.numTicket = numTicket;
        this.idCuadrilla = idCuadrilla;
        this.fechaEmision = fechaEmision;
        this.prioridad = prioridad;
        this.estadoOT = estadoOT;
        this.comentarios = comentarios;
        this.coordenadas = coordenadas;
        this.archivoActa = "";
        this.informeTecnico = "";
        this.firmaDigital = "";
        this.conformidad = false;
    }

    public String getNumOT() {
        return numOT;
    }

    public void setNumOT(String numOT) {
        this.numOT = numOT;
    }

    public String getNumTicket() {
        return numTicket;
    }

    public void setNumTicket(String numTicket) {
        this.numTicket = numTicket;
    }

    public String getIdCuadrilla() {
        return idCuadrilla;
    }

    public void setIdCuadrilla(String idCuadrilla) {
        this.idCuadrilla = idCuadrilla;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstadoOT() {
        return estadoOT;
    }

    public void setEstadoOT(String estadoOT) {
        this.estadoOT = estadoOT;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public String getCoordenadas() {
        return coordenadas;
    }

    public void setCoordenadas(String coordenadas) {
        this.coordenadas = coordenadas;
    }

    public String getArchivoActa() {
        return archivoActa;
    }

    public void setArchivoActa(String archivoActa) {
        this.archivoActa = archivoActa;
    }

    public String getInformeTecnico() {
        return informeTecnico;
    }

    public void setInformeTecnico(String informeTecnico) {
        this.informeTecnico = informeTecnico;
    }

    public String getFirmaDigital() {
        return firmaDigital;
    }

    public void setFirmaDigital(String firmaDigital) {
        this.firmaDigital = firmaDigital;
    }

    public boolean isConformidad() {
        return conformidad;
    }

    public void setConformidad(boolean conformidad) {
        this.conformidad = conformidad;
    }
}
