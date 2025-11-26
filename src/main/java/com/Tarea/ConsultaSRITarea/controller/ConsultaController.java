package com.Tarea.ConsultaSRITarea.controller;

import com.Tarea.ConsultaSRITarea.model.ContribuyenteRequest;
import com.Tarea.ConsultaSRITarea.model.ContribuyenteResponse;
import com.Tarea.ConsultaSRITarea.model.LicenciaResponse;
import com.Tarea.ConsultaSRITarea.model.VehiculoResponse;
import com.Tarea.ConsultaSRITarea.service.ConsultaServicio;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ConsultaController {

    private final ConsultaServicio consultaServicio;

    public ConsultaController(ConsultaServicio consultaServicio) {
        this.consultaServicio = consultaServicio;
    }

    @PostMapping("/contribuyente")
    public ResponseEntity<ContribuyenteResponse> consultarContribuyente(
            @Valid @RequestBody ContribuyenteRequest request) {
        return ResponseEntity.ok(consultaServicio.consultarContribuyente(request));
    }

    @GetMapping("/vehiculo")
    public ResponseEntity<VehiculoResponse> consultarVehiculo(@RequestParam String placa) {
        return ResponseEntity.ok(consultaServicio.consultarVehiculo(placa));
    }

    @GetMapping("/licencia")
    public ResponseEntity<LicenciaResponse> consultarLicencia(
            @RequestParam String cedula,
            @RequestParam String placa) {
        return ResponseEntity.ok(consultaServicio.consultarLicencia(cedula, placa));
    }
}
