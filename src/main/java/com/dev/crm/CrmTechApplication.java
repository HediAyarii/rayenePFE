package com.dev.crm;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "CRM Tech Web Service API",
                version = "1.0.0",
                description = "REST API for CRM Tech"
        ),
        servers = {
                @Server(url = "http://localhost:8070", description = "server local url")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
@SpringBootApplication
public class CrmTechApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrmTechApplication.class, args);
    }

}
