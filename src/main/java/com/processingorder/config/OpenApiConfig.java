package com.processingorder.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI orderEnricherOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Order Enricher API")
                .description("API documentation for Order Processing & Data Enrichment Service")
                .version("1.0.0"));
    }
}
