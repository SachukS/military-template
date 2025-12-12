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
import ua.edu.viti.military.dto.MilitaryUnitDto;
import ua.edu.viti.military.exception.ErrorResponse;
import ua.edu.viti.military.service.MilitaryUnitService;

import java.util.List;

@RestController
@RequestMapping("/api/military-units")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Military Units", description = "API для управління військовими підрозділами")
public class MilitaryUnitController {

    private final MilitaryUnitService militaryUnitService;

    @GetMapping
    @Operation(summary = "Отримати всі військові підрозділи")
    @ApiResponse(responseCode = "200", description = "Список військових підрозділів")
    public ResponseEntity<List<MilitaryUnitDto>> getAll(
            @Parameter(description = "Фільтр по типу підрозділу (ID)")
            @RequestParam(required = false) Long unitTypeId,
            @Parameter(description = "Пошук по назві")
            @RequestParam(required = false) String search) {
        log.info("REST request to get all military units");
        List<MilitaryUnitDto> units;
        if (unitTypeId != null) {
            units = militaryUnitService.getByUnitType(unitTypeId);
        } else if (search != null) {
            units = militaryUnitService.searchByName(search);
        } else {
            units = militaryUnitService.getAll();
        }
        return ResponseEntity.ok(units);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати військовий підрозділ за ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Підрозділ знайдено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено")
    })
    public ResponseEntity<MilitaryUnitDto> getById(
            @Parameter(description = "ID підрозділу", required = true)
            @PathVariable Long id) {
        log.info("REST request to get military unit by ID: {}", id);
        MilitaryUnitDto unit = militaryUnitService.getById(id);
        return ResponseEntity.ok(unit);
    }

    @PostMapping
    @Operation(summary = "Створити новий військовий підрозділ")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Підрозділ успішно створено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Конфлікт - код уже існує")
    })
    public ResponseEntity<MilitaryUnitDto> create(
            @Valid @RequestBody MilitaryUnitDto dto) {
        log.info("REST request to create military unit: {}", dto.getName());
        MilitaryUnitDto created = militaryUnitService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити військовий підрозділ")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Підрозділ успішно оновлено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено"),
            @ApiResponse(responseCode = "409", description = "Конфлікт - код вже існує")
    })
    public ResponseEntity<MilitaryUnitDto> update(
            @Parameter(description = "ID підрозділу", required = true)
            @PathVariable Long id,
            @Valid @RequestBody MilitaryUnitDto dto) {
        log.info("REST request to update military unit: {}", id);
        MilitaryUnitDto updated = militaryUnitService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити військовий підрозділ")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Підрозділ успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID підрозділу", required = true)
            @PathVariable Long id) {
        log.info("REST request to delete military unit: {}", id);
        militaryUnitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
