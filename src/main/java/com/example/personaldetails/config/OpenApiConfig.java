package com.example.personaldetails.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Personal Details API",
        version = "1.0",
        description = "Submit personal details"
))
public class OpenApiConfig {
}
