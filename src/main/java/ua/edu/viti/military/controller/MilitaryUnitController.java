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
import ua.edu.viti.military.dto.request.MilitaryUnitRequest;
import ua.edu.viti.military.dto.response.MilitaryUnitResponse;
import ua.edu.viti.military.service.MilitaryUnitService;

import java.util.List;

@RestController
@RequestMapping("/api/military-units")
@RequiredArgsConstructor
@Tag(name = "Military Units", description = "API для управління військовими підрозділами")
public class MilitaryUnitController {

    private final MilitaryUnitService militaryUnitService;

    @PostMapping
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN', 'COMMANDER')")
    @Operation(summary = "Створити новий підрозділ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Підрозділ успішно створено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу/батьківський підрозділ/командир не знайдено"),
            @ApiResponse(responseCode = "409", description = "Підрозділ з таким кодом вже існує")
    })
    public ResponseEntity<MilitaryUnitResponse> create(@Valid @RequestBody MilitaryUnitRequest request) {
        MilitaryUnitResponse response = militaryUnitService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Отримати всі підрозділи")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список підрозділів")
    public ResponseEntity<List<MilitaryUnitResponse>> findAll() {
        List<MilitaryUnitResponse> response = militaryUnitService.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати підрозділ за ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Підрозділ знайдено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено")
    })
    public ResponseEntity<MilitaryUnitResponse> findById(
            @Parameter(description = "ID підрозділу") @PathVariable Long id) {
        MilitaryUnitResponse response = militaryUnitService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/code/{code}")
    @Operation(summary = "Отримати підрозділ за кодом")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Підрозділ знайдено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено")
    })
    public ResponseEntity<MilitaryUnitResponse> findByCode(
            @Parameter(description = "Код підрозділу") @PathVariable String code) {
        MilitaryUnitResponse response = militaryUnitService.findByCode(code);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/type/{unitTypeId}")
    @Operation(summary = "Отримати підрозділи за типом")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<MilitaryUnitResponse>> findByUnitType(
            @Parameter(description = "ID типу підрозділу") @PathVariable Long unitTypeId) {
        List<MilitaryUnitResponse> response = militaryUnitService.findByUnitTypeId(unitTypeId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/root")
    @Operation(summary = "Отримати кореневі підрозділи (без батьківського)")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<MilitaryUnitResponse>> findRootUnits() {
        List<MilitaryUnitResponse> response = militaryUnitService.findRootUnits();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{parentId}/children")
    @Operation(summary = "Отримати дочірні підрозділи")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<MilitaryUnitResponse>> findChildUnits(
            @Parameter(description = "ID батьківського підрозділу") @PathVariable Long parentId) {
        List<MilitaryUnitResponse> response = militaryUnitService.findChildUnits(parentId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN', 'COMMANDER')")
    @Operation(summary = "Оновити підрозділ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Підрозділ успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані або бізнес-правило порушено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено"),
            @ApiResponse(responseCode = "409", description = "Підрозділ з таким кодом вже існує")
    })
    public ResponseEntity<MilitaryUnitResponse> update(
            @Parameter(description = "ID підрозділу") @PathVariable Long id,
            @Valid @RequestBody MilitaryUnitRequest request) {
        MilitaryUnitResponse response = militaryUnitService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN', 'COMMANDER')")
    @Operation(summary = "Видалити підрозділ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Підрозділ успішно видалено"),
            @ApiResponse(responseCode = "400", description = "Неможливо видалити підрозділ з дочірніми"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID підрозділу") @PathVariable Long id) {
        militaryUnitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
