package com.juan.libreria.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de OpenAPI/Swagger para la documentación de la API.
 * Define la información general de la API, contacto y licencia.
 * 
 * @author Juan
 * @version 1.0
 */
@Configuration
public class OpenApiConfig {

    /**
     * Configuración de OpenAPI para Swagger UI.
     * 
     * @return Configuración de OpenAPI
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API de Gestión de Librería")
                .version("1.0.0")
                .description("API REST para la gestión de libros en una librería. " +
                    "Proporciona endpoints para crear, leer, actualizar y eliminar libros. " +
                    "Implementa arquitectura hexagonal con separación clara de responsabilidades.")
                .contact(new Contact()
                    .name("Juan")
                    .email("juan@example.com"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}

