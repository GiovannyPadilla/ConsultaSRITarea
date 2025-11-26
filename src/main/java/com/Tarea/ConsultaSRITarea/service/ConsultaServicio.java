package com.Tarea.ConsultaSRITarea.service;

import com.Tarea.ConsultaSRITarea.client.SRIClient;
import com.Tarea.ConsultaSRITarea.model.ContribuyenteRequest;
import com.Tarea.ConsultaSRITarea.model.ContribuyenteResponse;
import com.Tarea.ConsultaSRITarea.model.LicenciaResponse;
import com.Tarea.ConsultaSRITarea.model.VehiculoResponse;
import org.springframework.stereotype.Service;

@Service
public class ConsultaServicio {

    private final SRIClient sriClient;
    private final ANTService antService;

    public ConsultaServicio(SRIClient sriClient, ANTService antService) {
        this.sriClient = sriClient;
        this.antService = antService;
    }

    public ContribuyenteResponse consultarContribuyente(ContribuyenteRequest request) {
        boolean existe = sriClient.existeContribuyente(request.getRuc());
        if (!existe) {
            throw new RuntimeException("El RUC no corresponde a un contribuyente registrado en el SRI");
        }

        ContribuyenteResponse resp = sriClient.obtenerContribuyente(request.getRuc());
        if (!resp.isPersonaNatural()) {
            throw new RuntimeException("El RUC no corresponde a una persona natural");
        }
        return resp;
    }

    public VehiculoResponse consultarVehiculo(String placa) {
        return sriClient.obtenerVehiculoPorPlaca(placa);
    }

    public LicenciaResponse consultarLicencia(String cedula, String placa) {
        return antService.consultarLicenciaConCache(cedula, placa);
    }
}
