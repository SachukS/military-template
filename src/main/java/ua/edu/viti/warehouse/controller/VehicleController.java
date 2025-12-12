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
import ua.edu.viti.warehouse.dto.request.VehicleCreateDTO;
import ua.edu.viti.warehouse.dto.request.VehicleUpdateDTO;
import ua.edu.viti.warehouse.dto.response.VehicleResponseDTO;
import ua.edu.viti.warehouse.entity.FuelType;
import ua.edu.viti.warehouse.entity.VehicleStatus;
import ua.edu.viti.warehouse.exception.ErrorResponse;
import ua.edu.viti.warehouse.service.VehicleService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
@Slf4j
@Tag(
        name = "Vehicles",
        description = "API для управління військовим транспортом. " +
                "Дозволяє створювати, переглядати, оновлювати та видаляти техніку. " +
                "Включає функції контролю технічного обслуговування."
)
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    @Operation(
            summary = "Створити новий транспорт",
            description = """
                    Створює новий транспорт в системі.
                    
                    **Бізнес-правила:**
                    - Реєстраційний номер має бути унікальним
                    - Категорія має існувати в системі
                    - Якщо вказаний водій - він має бути активним
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Транспорт успішно створено",
                    content = @Content(schema = @Schema(implementation = VehicleResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації або порушення бізнес-правил",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Категорія або водій не знайдені",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Транспорт з таким реєстраційним номером вже існує",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<VehicleResponseDTO> create(
            @Valid @RequestBody VehicleCreateDTO createDTO) {

        log.info("REST request to create vehicle: {}", createDTO.getRegistrationNumber());
        VehicleResponseDTO created = vehicleService.create(createDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати транспорт за ID",
            description = "Повертає детальну інформацію про транспорт за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Транспорт успішно отримано",
                    content = @Content(schema = @Schema(implementation = VehicleResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Транспорт не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<VehicleResponseDTO> getById(
            @Parameter(description = "ID транспорту", required = true, example = "1")
            @PathVariable Long id) {

        log.info("REST request to get vehicle by ID: {}", id);
        VehicleResponseDTO vehicle = vehicleService.getById(id);
        return ResponseEntity.ok(vehicle);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список транспорту",
            description = """
                    Повертає список транспорту з можливістю фільтрації по:
                    - Статусу (OPERATIONAL, IN_MAINTENANCE, OUT_OF_SERVICE, WRITTEN_OFF)
                    - Типу палива (DIESEL, PETROL, HYBRID, ELECTRIC)
                    - Категорії (за ID)
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Список транспорту успішно отримано",
            content = @Content(schema = @Schema(implementation = VehicleResponseDTO.class))
    )
    public ResponseEntity<List<VehicleResponseDTO>> getAll(
            @Parameter(description = "Фільтр по статусу", example = "OPERATIONAL", required = false)
            @RequestParam(required = false) VehicleStatus status,

            @Parameter(description = "Фільтр по типу палива", example = "DIESEL", required = false)
            @RequestParam(required = false) FuelType fuelType,

            @Parameter(description = "Фільтр по ID категорії", example = "1", required = false)
            @RequestParam(required = false) Long categoryId) {

        log.info("REST request to get all vehicles with filters: status={}, fuelType={}, categoryId={}",
                status, fuelType, categoryId);
        List<VehicleResponseDTO> vehicles = vehicleService.getAll(status, fuelType, categoryId);
        return ResponseEntity.ok(vehicles);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити транспорт",
            description = "Оновлює інформацію про існуючий транспорт. " +
                    "Дозволяє часткове оновлення (передайте тільки поля що потрібно змінити)."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Транспорт успішно оновлено",
                    content = @Content(schema = @Schema(implementation = VehicleResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації або порушення бізнес-правил",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Транспорт не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<VehicleResponseDTO> update(
            @Parameter(description = "ID транспорту", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody VehicleUpdateDTO updateDTO) {

        log.info("REST request to update vehicle {}", id);
        VehicleResponseDTO updated = vehicleService.update(id, updateDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити транспорт",
            description = "Видаляє транспорт з системи"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Транспорт успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Транспорт не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID транспорту", required = true, example = "1")
            @PathVariable Long id) {

        log.info("REST request to delete vehicle: {}", id);
        vehicleService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/requiring-maintenance")
    @Operation(
            summary = "Транспорт що потребує ТО",
            description = """
                    Повертає список транспорту, який потребує технічного обслуговування.
                    
                    Умова: (поточний пробіг - пробіг останнього ТО) >= інтервал ТО
                    
                    Це важливий endpoint для управління плануванням ТО.
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Список транспорту що потребує ТО успішно отримано",
            content = @Content(schema = @Schema(implementation = VehicleResponseDTO.class))
    )
    public ResponseEntity<List<VehicleResponseDTO>> getRequiringMaintenance() {

        log.info("REST request to get vehicles requiring maintenance");
        List<VehicleResponseDTO> vehicles = vehicleService.findVehiclesRequiringMaintenance();
        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("/by-driver/{driverId}")
    @Operation(
            summary = "Транспорт по водію",
            description = "Повертає список всього транспорту, призначеного конкретному водію"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список успішно отримано",
                    content = @Content(schema = @Schema(implementation = VehicleResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Водій не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<List<VehicleResponseDTO>> getByDriver(
            @Parameter(description = "ID водія", required = true, example = "1")
            @PathVariable Long driverId) {

        log.info("REST request to get vehicles for driver: {}", driverId);
        List<VehicleResponseDTO> vehicles = vehicleService.getByDriver(driverId);
        return ResponseEntity.ok(vehicles);
    }
}
