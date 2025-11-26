package com.Tarea.ConsultaSRITarea.model;

import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.util.List;

@Slf4j
public class LicenciaResponse implements Serializable {
    private static final long serialVersionUID = 1L;


    private String cedula;
    private int puntos;
    private List<CitacionDTO> citaciones;
    private String fuente;

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public int getPuntos() { return puntos; }
    public void setPuntos(int puntos) { this.puntos = puntos; }

    public List<CitacionDTO> getCitaciones() { return citaciones; }
    public void setCitaciones(List<CitacionDTO> citaciones) { this.citaciones = citaciones; }

    public String getFuente() { return fuente; }
    public void setFuente(String fuente) { this.fuente = fuente; }
}
