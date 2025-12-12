package ua.edu.viti.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.warehouse.dto.request.DriverCreateDTO;
import ua.edu.viti.warehouse.dto.request.DriverUpdateDTO;
import ua.edu.viti.warehouse.dto.response.DriverResponseDTO;
import ua.edu.viti.warehouse.exception.ErrorResponse;
import ua.edu.viti.warehouse.service.DriverService;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
@Slf4j
@Tag(
        name = "Drivers",
        description = "API для управління водіями військового транспорту. " +
                "Дозволяє створювати, переглядати, оновлювати та видаляти дані водіїв. " +
                "Включає функції контролю дійсності посвідчень та активності."
)
public class DriverController {

    private final DriverService driverService;

    @PostMapping
    @Operation(
            summary = "Створити нового водія",
            description = """
                    Створює нового водія в системі.
                    
                    **Бізнес-правила:**
                    - Військовий ID має бути унікальним
                    - Номер посвідчення (якщо вказано) має бути унікальним
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Водій успішно створено",
                    content = @Content(schema = @Schema(implementation = DriverResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Водій з таким військовим ID або посвідченням вже існує",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<DriverResponseDTO> create(
            @Valid @RequestBody DriverCreateDTO createDTO) {

        log.info("REST request to create driver: {}", createDTO.getMilitaryId());
        DriverResponseDTO created = driverService.create(createDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати водія за ID",
            description = "Повертає детальну інформацію про водія за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Водій успішно отримано",
                    content = @Content(schema = @Schema(implementation = DriverResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Водія не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<DriverResponseDTO> getById(
            @Parameter(description = "ID водія", required = true, example = "1")
            @PathVariable Long id) {

        log.info("REST request to get driver by ID: {}", id);
        DriverResponseDTO driver = driverService.getById(id);
        return ResponseEntity.ok(driver);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список водіїв",
            description = """
                    Повертає список водіїв з можливістю фільтрації по:
                    - Статусу активності (активні/неактивні)
                    - Прізвищу (частковий пошук, case-insensitive)
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Список водіїв успішно отримано",
            content = @Content(schema = @Schema(implementation = DriverResponseDTO.class))
    )
    public ResponseEntity<List<DriverResponseDTO>> getAll(
            @Parameter(description = "Фільтр по статусу активності", example = "true", required = false)
            @RequestParam(required = false) Boolean isActive,

            @Parameter(description = "Фільтр по прізвищу (частковий пошук)", example = "Іванов", required = false)
            @RequestParam(required = false) String lastName) {

        log.info("REST request to get all drivers with filters: isActive={}, lastName={}", isActive, lastName);
        List<DriverResponseDTO> drivers = driverService.getAll(isActive, lastName);
        return ResponseEntity.ok(drivers);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити водія",
            description = "Оновлює інформацію про існуючого водія. " +
                    "Дозволяє часткове оновлення (передайте тільки поля що потрібно змінити)."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Водій успішно оновлено",
                    content = @Content(schema = @Schema(implementation = DriverResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Водія не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Новий номер посвідчення порушує унікальність",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<DriverResponseDTO> update(
            @Parameter(description = "ID водія", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody DriverUpdateDTO updateDTO) {

        log.info("REST request to update driver: {}", id);
        DriverResponseDTO updated = driverService.update(id, updateDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити водія",
            description = "Видаляє водія з системи"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Водій успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Водія не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID водія", required = true, example = "1")
            @PathVariable Long id) {

        log.info("REST request to delete driver: {}", id);
        driverService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/licenses-expiring")
    @Operation(
            summary = "Водії з посвідченнями що закінчуються",
            description = """
                    Повертає список водіїв, посвідчення яких закінчується в найближчі N днів.
                    
                    Використовується для сповіщень про необхідність обновлення ліцензій.
                    За замовчуванням перевіряє 60 днів вперед.
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Список успішно отримано",
            content = @Content(schema = @Schema(implementation = DriverResponseDTO.class))
    )
    public ResponseEntity<List<DriverResponseDTO>> getDriversWithExpiringLicenses(
            @Parameter(description = "Кількість днів для перевірки", example = "60", required = false)
            @RequestParam(defaultValue = "60") int daysThreshold) {

        log.info("REST request to get drivers with licenses expiring in {} days", daysThreshold);
        List<DriverResponseDTO> drivers = driverService.findDriversWithExpiringLicenses(daysThreshold);
        return ResponseEntity.ok(drivers);
    }

    @GetMapping("/active-with-valid-licenses")
    @Operation(
            summary = "Активні водії з дійсним посвідченням",
            description = """
                    Повертає список активних водіїв, у яких посвідчення дійсне.
                    
                    Ці водії можуть управляти військовим транспортом.
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Список успішно отримано",
            content = @Content(schema = @Schema(implementation = DriverResponseDTO.class))
    )
    public ResponseEntity<List<DriverResponseDTO>> getActiveDriversWithValidLicenses() {

        log.info("REST request to get active drivers with valid licenses");
        List<DriverResponseDTO> drivers = driverService.findActiveDriversWithValidLicenses();
        return ResponseEntity.ok(drivers);
    }
}
