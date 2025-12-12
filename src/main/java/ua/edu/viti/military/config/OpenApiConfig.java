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
                        .title("Military Vehicle Management API - Варіант B")
                        .version("1.0.0")
                        .description("REST API для системи управління військовим транспортом.\n\n" +
                                "**Функціональність:**\n" +
                                "- Управління категоріями транспорту\n" +
                                "- CRUD операції з транспортом та водіями\n" +
                                "- Фільтрація та пошук\n" +
                                "- Контроль ТО та сумісності водіїв\n\n" +
                                "**Технології:** Spring Boot 3.2, Spring Data JPA, PostgreSQL")
                        .contact(new Contact()
                                .name("Ваше ім'я")
                                .email("your.email@viti.edu.ua"))
                        .license(new License().name("Educational Use Only")))
                .servers(List.of(
                        new Server().url("http://localhost:8080"),
                        new Server().url("https://api.example.com")
                ));
    }
}
