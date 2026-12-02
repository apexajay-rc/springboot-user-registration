
package com.training.userregistration.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "User Registration API",
        version = "1.0",
        description = "Beginner Spring Boot user registration and CRUD API"
    ),
    servers = {
        @Server(
            url = "/",
            description = "Current application host"
        )
    }
)
public class OpenApiConfig {
}
