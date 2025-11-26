package com.Tarea.ConsultaSRITarea.model;

import java.io.Serializable;
import java.time.LocalDate;

public class CitacionDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String numero;
    private LocalDate fecha;
    private String motivo;
    private double valor;

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
}
