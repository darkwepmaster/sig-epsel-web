package com.epsel.sig.model;

public class Incidencia {
    private int id;
    private String nroSuministro;
    private String tipoAveria;
    private String referenciaUbicacion;
    private String estado;
    private String fechaRegistro;

    public Incidencia() {}

    public Incidencia(int id, String nroSuministro, String tipoAveria, String referenciaUbicacion, String estado, String fechaRegistro) {
        this.id = id;
        this.nroSuministro = nroSuministro;
        this.tipoAveria = tipoAveria;
        this.referenciaUbicacion = referenciaUbicacion;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNroSuministro() { return nroSuministro; }
    public void setNroSuministro(String nroSuministro) { this.nroSuministro = nroSuministro; }
    public String getTipoAveria() { return tipoAveria; }
    public void setTipoAveria(String tipoAveria) { this.tipoAveria = tipoAveria; }
    public String getReferenciaUbicacion() { return referenciaUbicacion; }
    public void setReferenciaUbicacion(String referenciaUbicacion) { this.referenciaUbicacion = referenciaUbicacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
