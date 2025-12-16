package com.casoprofe.probando2.shared.infrastructure.documentation.openapi.configuration;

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
 * Configuration class for OpenAPI/Swagger documentation for FIRSTstudent Platform.
 * </p>
 *
 * @author Carlos Flores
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
    public OpenAPI firstStudentPlatformOpenApi() {
        var openApi = new OpenAPI();
        openApi
                .info(new Info()
                        .title(this.applicationName)
                        .description(this.applicationDescription)
                        .version(this.applicationVersion)
                        .license(new License().name("Apache 2.0")
                                .url("https://springdoc.org")))
                .externalDocs(new ExternalDocumentation()
                        .description("FIRSTstudent Platform Documentation")
                        .url("https://firststudentinc.com/"));

        return openApi;
    }
}

