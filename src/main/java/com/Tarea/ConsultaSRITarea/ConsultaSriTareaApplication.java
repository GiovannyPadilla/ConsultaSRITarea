package com.Tarea.ConsultaSRITarea;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.retry.annotation.EnableRetry;

@EnableCaching
@EnableRetry
@SpringBootApplication
public class ConsultaSriTareaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsultaSriTareaApplication.class, args);
	}

}
