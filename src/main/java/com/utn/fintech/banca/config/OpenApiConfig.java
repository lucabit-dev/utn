package com.utn.fintech.banca.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI definicionApiBancaria() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Bancaria")
                        .description("Servicio REST para gestión de cuentas y transferencias bancarias.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipo FinTech UTN")
                                .email("fintech@ejemplo.com"))
                        .license(new License()
                                .name("Uso académico")
                                .url("https://www.utn.edu.ar")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Entorno local")));
    }
}
