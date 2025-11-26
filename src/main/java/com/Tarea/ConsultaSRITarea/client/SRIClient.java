package com.Tarea.ConsultaSRITarea.client;

import com.Tarea.ConsultaSRITarea.model.ContribuyenteResponse;
import com.Tarea.ConsultaSRITarea.model.VehiculoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class SRIClient {

    private final RestTemplate restTemplate;

    @Value("${sri.base-url}")
    private String baseUrl;

    @Value("${sri.contribuyente-existe}")
    private String existePath;

    @Value("${sri.contribuyente-detalle}")
    private String detallePath;

    @Value("${sri.vehiculo-detalle}")
    private String vehiculoPath;

    public SRIClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean existeContribuyente(String ruc) {
        String url = baseUrl + existePath + ruc;
        Boolean result = restTemplate.getForObject(url, Boolean.class);
        return Boolean.TRUE.equals(result);
    }

    public ContribuyenteResponse obtenerContribuyente(String ruc) {
        String url = baseUrl + detallePath + ruc;
        return restTemplate.getForObject(url, ContribuyenteResponse.class);
    }

    public VehiculoResponse obtenerVehiculoPorPlaca(String placa) {
        String url = baseUrl + vehiculoPath + placa;
        return restTemplate.getForObject(url, VehiculoResponse.class);
    }
}
