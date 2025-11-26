package com.Tarea.ConsultaSRITarea.repository;

import com.Tarea.ConsultaSRITarea.model.LicenciaResponse;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.Optional;

@Repository
public class CacheRepository {

    private static final String KEY_PREFIX = "licencia:";

    private final RedisTemplate<String, Object> redisTemplate;

    public CacheRepository(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Optional<LicenciaResponse> getLicencia(String cedula) {
        try {
            Object value = redisTemplate.opsForValue().get(KEY_PREFIX + cedula);
            if (value instanceof LicenciaResponse licencia) {
                return Optional.of(licencia);
            }
        } catch (Exception e) {
            // log.warn("No se pudo leer de Redis, continuando sin caché", e);
        }
        return Optional.empty();
    }

    public void saveLicencia(String cedula, LicenciaResponse licencia) {
        try {
            redisTemplate.opsForValue()
                    .set(KEY_PREFIX + cedula, licencia, Duration.ofHours(24));
        } catch (Exception e) {
            // log.warn("No se pudo escribir en Redis, continuando sin caché", e);
        }
    }
}
