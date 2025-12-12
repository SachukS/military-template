package ua.edu.viti.military.controller;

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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ua.edu.viti.military.dto.UnitTypeDto;
import ua.edu.viti.military.exception.ErrorResponse;
import ua.edu.viti.military.service.UnitTypeService;

import java.util.List;

@RestController
@RequestMapping("/api/unit-types")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Unit Types", description = "API для управління типами військових підрозділів")
public class UnitTypeController {

    private final UnitTypeService unitTypeService;

    @GetMapping
    @Operation(summary = "Отримати всі типи підрозділів")
    @ApiResponse(responseCode = "200", description = "Список типів підрозділів")
    public ResponseEntity<List<UnitTypeDto>> getAll(
            @Parameter(description = "Пошук по назві (опційно)")
            @RequestParam(required = false) String search) {
        log.info("REST request to get all unit types" + (search != null ? " with search: " + search : ""));
        List<UnitTypeDto> unitTypes = search != null ? unitTypeService.searchByName(search) : unitTypeService.getAll();
        return ResponseEntity.ok(unitTypes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати тип підрозділу за ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тип підрозділу знайдено"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено")
    })
    public ResponseEntity<UnitTypeDto> getById(
            @Parameter(description = "ID типу підрозділу", required = true)
            @PathVariable Long id) {
        log.info("REST request to get unit type by ID: {}", id);
        UnitTypeDto unitType = unitTypeService.getById(id);
        return ResponseEntity.ok(unitType);
    }

    @PostMapping
    @Operation(summary = "Створити новий тип підрозділу")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Тип підрозділу успішно створено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Конфлікт - код уже існує", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<UnitTypeDto> create(
            @Valid @RequestBody UnitTypeDto dto) {
        log.info("REST request to create unit type: {}", dto.getName());
        UnitTypeDto created = unitTypeService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити тип підрозділу")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Тип підрозділу успішно оновлено"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено"),
            @ApiResponse(responseCode = "409", description = "Конфлікт - код вже існує")
    })
    public ResponseEntity<UnitTypeDto> update(
            @Parameter(description = "ID типу підрозділу", required = true)
            @PathVariable Long id,
            @Valid @RequestBody UnitTypeDto dto) {
        log.info("REST request to update unit type: {}", id);
        UnitTypeDto updated = unitTypeService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити тип підрозділу")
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
