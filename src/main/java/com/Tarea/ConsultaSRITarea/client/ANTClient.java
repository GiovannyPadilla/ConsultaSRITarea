package com.Tarea.ConsultaSRITarea.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ANTClient {

    private final RestTemplate restTemplate;

    @Value("${ant.base-url}")
    private String baseUrl;

    @Value("${ant.licencia-path}")
    private String licenciaPath;

    public ANTClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String consultarLicenciaHtml(String cedula, String placa) {
        String url = baseUrl + licenciaPath +
                "?ps_tipo_identificacion=CED" +
                "&ps_identificacion=" + cedula +
                "&ps_placa=" + placa;
        return restTemplate.getForObject(url, String.class);
    }
}
