package ua.edu.viti.military.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Military Warehouse API - Система МТЗ")  // <- ЗМІНІТЬ
                        .version("1.0.0")
                        .description(
                                "REST API для системи управління Системою МТЗ.\n\n" +
                                        "**Функціональність:**\n" +
                                        "- Управління категоріями\n" +
                                        "- CRUD операції з матеріалами/транспортом/персоналом\n" +
                                        "- Фільтрація та пошук\n" +
                                        "- Контроль термінів/ТО/контрактів\n\n" +
                                        "**Технології:** Spring Boot 3.2, Spring Data JPA, PostgreSQL"
                        )
                        .contact(new Contact()
                                .name("Гвілдіс Едуард")
                                .email("yeduard.hvildis@viti.edu.ua")
                        )
                        .license(new License()
                                .name("Educational Use Only")
                        )
                )
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Local Development Server"),
                        new Server()
                                .url("https://api.example.com")
                                .description("Production Server (якщо є)")
                ));
    }
}