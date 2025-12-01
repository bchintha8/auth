package com.megamart.auth_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggarDocs {
    @Bean
    public OpenAPI openAPI(){
        return new OpenAPI().info(new Info().description("Megamart Authentication service").title("Authentication service for megamart").version("1.0.0"));
    }
}
