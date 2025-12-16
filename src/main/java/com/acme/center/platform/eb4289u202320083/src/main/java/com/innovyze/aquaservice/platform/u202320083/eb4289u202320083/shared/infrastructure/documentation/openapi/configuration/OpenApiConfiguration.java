package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI Configuration
 * <p>
 * Configuration class for OpenAPI/Swagger documentation.
 * </p>
 *
 * @author [Your Name]
 */
@Configuration
public class OpenApiConfiguration {
    
    @Value("${spring.application.name}")
    String applicationName;

    @Value("${documentation.application.description}")
    String applicationDescription;

    @Value("${documentation.application.version}")
    String applicationVersion;

    /**
     * Creates the OpenAPI configuration bean
     * 
     * @return OpenAPI configuration object
     */
    @Bean
    public OpenAPI plasserTheurerPlatformOpenApi() {
        var openApi = new OpenAPI();
        openApi
                .info(new Info()
                        .title(this.applicationName)
                        .description(this.applicationDescription)
                        .version(this.applicationVersion)
                        .license(new License().name("Apache 2.0")
                                .url("https://springdoc.org")))
                .externalDocs(new ExternalDocumentation()
                        .description("Plasser & Theurer Platform Documentation")
                        .url("https://www.plassertheurer.com/"));

        return openApi;
    }
}

