package ua.edu.viti.warehouse.config;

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
                        .title("Military Warehouse API - Варіант A (МТЗ)")
                        .version("1.0.0")
                        .description(
                                "REST API для системи управління матеріально-технічним забезпеченням (МТЗ).\n\n" +
                                        "**Функціональність:**\n" +
                                        "- Управління категоріями матеріалів (боєприпаси, пальне, продовольство, медикаменти)\n" +
                                        "- CRUD операції з матеріалами та складами\n" +
                                        "- Контроль кількості та терміну придатності\n" +
                                        "- Фільтрація по статусу та категорії\n" +
                                        "- Отримання матеріалів що скоро закінчуються\n" +
                                        "- Контроль класу небезпеки матеріалів\n\n" +
                                        "**Технології:** Spring Boot 3.2, Spring Data JPA, PostgreSQL, SpringDoc OpenAPI"
                        )
                        .contact(new Contact()
                                .name("Військовий Заклад")
                                .email("contact@viti.edu.ua")
                        )
                        .license(new License()
                                .name("Military Use Only")
                        )
                )
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Локальний розробний сервер"),
                        new Server()
                                .url("https://api.warehouse.mil")
                                .description("Production Server")
                ));
    }
}
