package com.Tarea.ConsultaSRITarea.service;

import com.Tarea.ConsultaSRITarea.client.ANTClient;
import com.Tarea.ConsultaSRITarea.model.CitacionDTO;
import com.Tarea.ConsultaSRITarea.model.LicenciaResponse;
import com.Tarea.ConsultaSRITarea.repository.CacheRepository;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ANTService {

    private final ANTClient antClient;
    private final CacheRepository cacheRepository;

    public ANTService(ANTClient antClient, CacheRepository cacheRepository) {
        this.antClient = antClient;
        this.cacheRepository = cacheRepository;
    }

    public LicenciaResponse consultarLicenciaConCache(String cedula, String placa) {
        return cacheRepository.getLicencia(cedula)
                .map(cache -> {
                    cache.setFuente("CACHE");
                    return cache;
                })
                .orElseGet(() -> {
                    LicenciaResponse desdeAnt = consultarLicenciaEnANT(cedula, placa);
                    desdeAnt.setFuente("ANT");
                    cacheRepository.saveLicencia(cedula, desdeAnt);
                    return desdeAnt;
                });
    }

    @Retryable(maxAttempts = 3, backoff = @Backoff(delay = 2000))
    protected LicenciaResponse consultarLicenciaEnANT(String cedula, String placa) {
        String html = antClient.consultarLicenciaHtml(cedula, placa);
        // TODO: parsear html real
        int puntos = 30;                     // valor de ejemplo
        List<CitacionDTO> citaciones = Collections.emptyList();

        LicenciaResponse resp = new LicenciaResponse();
        resp.setCedula(cedula);
        resp.setPuntos(puntos);
        resp.setCitaciones(citaciones);
        return resp;
    }
}
