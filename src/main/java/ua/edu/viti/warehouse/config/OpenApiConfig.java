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
                        .title("Military Transport Service API")
                        .version("1.0.0")
                        .description("""
                                REST API для системи управління військовим транспортом.
                                
                                **Варіант B: Служба транспорту**
                                
                                **Функціональність:**
                                - Управління категоріями військової техніки
                                - CRUD операції з транспортом (техніка)
                                - Управління водіями
                                - Контроль технічного обслуговування (ТО)
                                - Контроль дійсності водійських посвідчень
                                - Фільтрація та пошук
                                
                                **Основні сутності:**
                                - **VehicleCategory** - категорія техніки (вантажна, спеціальна тощо)
                                - **Vehicle** - конкретна одиниця транспорту з даними про ТО
                                - **Driver** - водій з інформацією про ліцензію та статус
                                
                                **Ключові можливості:**
                                - Перевірка необхідності ТО по інтервалу пробігу
                                - Сповіщення про закінчення посвідчень водіїв
                                - Контроль активності та компетентності водіїв
                                - Зв'язок техніки та водіїв
                                
                                **Технології:**
                                - Spring Boot 3.2
                                - Spring Data JPA
                                - PostgreSQL
                                - Lombok
                                - Bean Validation
                                - SpringDoc OpenAPI (Swagger)
                                
                                **Доступ до UI:**
                                - Swagger UI: http://localhost:8080/swagger-ui.html
                                - OpenAPI JSON: http://localhost:8080/v3/api-docs
                                """)
                        .contact(new Contact()
                                .name("Адміністратор ВITI")
                                .email("admin@viti.edu.ua"
                                )
                        )
                        .license(new License()
                                .name("Educational Use Only")
                                .url("http://www.viti.edu.ua")
                        )
                )
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Local Development Server"),
                        new Server()
                                .url("https://api.military.gov.ua")
                                .description("Production Server (if available)")
                ));
    }
}
