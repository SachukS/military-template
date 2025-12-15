package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.UnitTypeCreateDTO;
import ua.edu.viti.military.dto.response.UnitTypeResponseDTO;
import ua.edu.viti.military.service.UnitTypeService;

import java.util.List;

@RestController
@RequestMapping("/api/unit-types")
@Tag(name = "Unit Types", description = "API для управління типами підрозділів")
public class UnitTypeController {

    private static final Logger log = LoggerFactory.getLogger(UnitTypeController.class);

    private final UnitTypeService unitTypeService;

    public UnitTypeController(UnitTypeService unitTypeService) {
        this.unitTypeService = unitTypeService;
    }

    @PostMapping
    @Operation(
            summary = "Створити новий тип підрозділу",
            description = "Створює новий тип підрозділу в системі. " +
                    "Перевіряє унікальність коду та назви."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Тип підрозділу успішно створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних"),
            @ApiResponse(responseCode = "409", description = "Тип підрозділу з таким кодом або назвою вже існує")
    })
    public ResponseEntity<UnitTypeResponseDTO> create(
            @Valid @RequestBody UnitTypeCreateDTO dto) {

        log.info("REST request to create unit type: {}", dto);

        UnitTypeResponseDTO created = unitTypeService.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати тип підрозділу за ID",
            description = "Повертає детальну інформацію про тип підрозділу за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тип підрозділу знайдено"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено")
    })
    public ResponseEntity<UnitTypeResponseDTO> getById(
            @Parameter(description = "ID типу підрозділу", required = true)
            @PathVariable Long id) {

        log.info("REST request to get unit type by ID: {}", id);

        UnitTypeResponseDTO unitType = unitTypeService.getById(id);

        return ResponseEntity.ok(unitType);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список всіх типів підрозділів",
            description = "Повертає список всіх типів підрозділів в системі"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    })
    public ResponseEntity<List<UnitTypeResponseDTO>> getAll() {

        log.info("REST request to get all unit types");

        List<UnitTypeResponseDTO> unitTypes = unitTypeService.getAll();

        return ResponseEntity.ok(unitTypes);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити тип підрозділу",
            description = "Оновлює інформацію про існуючий тип підрозділу"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тип підрозділу успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено"),
            @ApiResponse(responseCode = "409", description = "Конфлікт унікальності")
    })
    public ResponseEntity<UnitTypeResponseDTO> update(
            @Parameter(description = "ID типу підрозділу", required = true)
            @PathVariable Long id,
            @Valid @RequestBody UnitTypeCreateDTO dto) {

        log.info("REST request to update unit type {}: {}", id, dto);

        UnitTypeResponseDTO updated = unitTypeService.update(id, dto);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити тип підрозділу",
            description = "Видаляє тип підрозділу з системи"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Тип підрозділу успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID типу підрозділу", required = true)
            @PathVariable Long id) {

        log.info("REST request to delete unit type: {}", id);

        unitTypeService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
