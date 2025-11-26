package com.Tarea.ConsultaSRITarea.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ContribuyenteRequest{

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String ruc;

    // getters y setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }
}
