package com.example.demo.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    public static final String BEARER_AUTH = "Bearer Authentication";

    @Bean
    public OpenAPI myCustomConfig()
    {
        return new OpenAPI()
                .info(new Info()
                        .title("Demo Website APIs")
                        .description("Demo APIs secured with JWT Bearer Token")
                        .version("v1.0")
                )
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080/api/v1")
                                .description("Local Environment"),
                        new Server()
                                .url("https://api.demo.com/api/v1")
                                .description("Production Environment")
                ))
                .addSecurityItem(new SecurityRequirement().addList(BEARER_AUTH))
                .components(new Components()
                        .addSecuritySchemes(BEARER_AUTH, jwtSecurityScheme())
                );
    }

    private SecurityScheme jwtSecurityScheme() {
        return new SecurityScheme()
                .name("Authorization")           // Header name
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .description(
                        """
                            Enter only JWT token as: <your-token>
                            Example(only token):
                            Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
                        """
                );
    }
}