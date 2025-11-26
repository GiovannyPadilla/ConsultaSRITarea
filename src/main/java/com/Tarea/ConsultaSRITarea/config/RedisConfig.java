package com.Tarea.ConsultaSRITarea.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RedisConfig {

    // Bean para consumir APIs externas (SRI / ANT)
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    // Bean de RedisTemplate<String, Object> usado en CacheRepository
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        return template;
    }
}
