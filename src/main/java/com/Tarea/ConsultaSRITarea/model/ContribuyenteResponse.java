package com.Tarea.ConsultaSRITarea.model;

public class ContribuyenteResponse {

    private String ruc;
    private String nombreCompleto;
    private String tipoContribuyente;
    private boolean personaNatural;

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getTipoContribuyente() { return tipoContribuyente; }
    public void setTipoContribuyente(String tipoContribuyente) { this.tipoContribuyente = tipoContribuyente; }

    public boolean isPersonaNatural() { return personaNatural; }
    public void setPersonaNatural(boolean personaNatural) { this.personaNatural = personaNatural; }
}
