package com.hack.on.demo.SmartTraffic.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Smart Traffic API",
                version = "1.0",
                description = "API para la gestión inteligente de semáforos, con procesamiento de datos de cámaras y PLC."
        )
)
public class OpenApiConfig {
}