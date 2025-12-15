package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.UnitTypeRequest;
import ua.edu.viti.military.dto.response.UnitTypeResponse;
import ua.edu.viti.military.service.UnitTypeService;

import java.util.List;

@RestController
@RequestMapping("/api/unit-types")
@RequiredArgsConstructor
@Tag(name = "Unit Types", description = "API для управління типами підрозділів")
public class UnitTypeController {

    private final UnitTypeService unitTypeService;

    @PostMapping
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Створити новий тип підрозділу")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Тип підрозділу успішно створено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані"),
            @ApiResponse(responseCode = "409", description = "Тип підрозділу з таким кодом/назвою вже існує")
    })
    public ResponseEntity<UnitTypeResponse> create(@Valid @RequestBody UnitTypeRequest request) {
        UnitTypeResponse response = unitTypeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Отримати всі типи підрозділів")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список типів підрозділів")
    public ResponseEntity<List<UnitTypeResponse>> findAll() {
        List<UnitTypeResponse> response = unitTypeService.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати тип підрозділу за ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Тип підрозділу знайдено"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено")
    })
    public ResponseEntity<UnitTypeResponse> findById(
            @Parameter(description = "ID типу підрозділу") @PathVariable Long id) {
        UnitTypeResponse response = unitTypeService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Отримати тип підрозділу за кодом")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Тип підрозділу знайдено"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено")
    })
    public ResponseEntity<UnitTypeResponse> findByCode(
            @Parameter(description = "Код типу підрозділу") @PathVariable String code) {
        UnitTypeResponse response = unitTypeService.findByCode(code);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/hierarchy/{hierarchy}")
    @Operation(summary = "Отримати типи підрозділів за рівнем ієрархії")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<UnitTypeResponse>> findByHierarchy(
            @Parameter(description = "Рівень ієрархії (1-відділення, 2-взвод, 3-рота, 4-батальйон)") 
            @PathVariable Integer hierarchy) {
        List<UnitTypeResponse> response = unitTypeService.findByHierarchy(hierarchy);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Оновити тип підрозділу")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Тип підрозділу успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено"),
            @ApiResponse(responseCode = "409", description = "Тип підрозділу з таким кодом/назвою вже існує")
    })
    public ResponseEntity<UnitTypeResponse> update(
            @Parameter(description = "ID типу підрозділу") @PathVariable Long id,
            @Valid @RequestBody UnitTypeRequest request) {
        UnitTypeResponse response = unitTypeService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN')")
    @Operation(summary = "Видалити тип підрозділу")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Тип підрозділу успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID типу підрозділу") @PathVariable Long id) {
        unitTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
