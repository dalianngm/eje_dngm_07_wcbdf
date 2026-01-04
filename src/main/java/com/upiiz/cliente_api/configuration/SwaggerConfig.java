package com.upiiz.cliente_api.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.*;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API Clientes",
                description = "Documentación de la API para gestión de clientes",
                version = "1.1.0",
                termsOfService = "http://localhost:8080/terms",
                contact = @Contact(
                        name = "Naomi Garcia",
                        email = "naomi@upiiz.edu.mx",
                        url = "https://github.com/naomigarcia"
                ),
                license = @License(
                        name = "MIT",
                        url = "https://opensource.org/licenses/MIT"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Servidor local"
                )
        }
)
public class SwaggerConfig {
}
