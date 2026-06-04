package com.miseia.springboot.tareas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Tareas")
                        .version("1.0.0")
                        .description("API REST para gestionar una lista de tareas con base de datos SQL")
                        .contact(new Contact()
                                .name("Diego Celery")));
    }
}
