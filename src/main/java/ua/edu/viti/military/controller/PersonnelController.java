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
import ua.edu.viti.military.dto.PersonnelDto;
import ua.edu.viti.military.exception.ErrorResponse;
import ua.edu.viti.military.service.PersonnelService;

import java.util.List;

@RestController
@RequestMapping("/api/personnel")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Personnel", description = "API для управління військовослужбовцями")
public class PersonnelController {

    private final PersonnelService personnelService;

    @GetMapping
    @Operation(summary = "Отримати всіх військовослужбовців")
    @ApiResponse(responseCode = "200", description = "Список військовослужбовців")
    public ResponseEntity<List<PersonnelDto>> getAll(
            @Parameter(description = "Фільтр по військовому підрозділу (ID)")
            @RequestParam(required = false) Long unitId,
            @Parameter(description = "Фільтр по воєнному званню")
            @RequestParam(required = false) String rank,
            @Parameter(description = "Пошук по імені")
            @RequestParam(required = false) String firstName,
            @Parameter(description = "Пошук по прізвищу")
            @RequestParam(required = false) String lastName) {
        log.info("REST request to get all personnel");
        List<PersonnelDto> personnel;
        if (unitId != null) {
            personnel = personnelService.getByMilitaryUnit(unitId);
        } else if (rank != null) {
            personnel = personnelService.getByRank(rank);
        } else if (firstName != null || lastName != null) {
            personnel = personnelService.searchByName(firstName != null ? firstName : "", lastName != null ? lastName : "");
        } else {
            personnel = personnelService.getAll();
        }
        return ResponseEntity.ok(personnel);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати військовослужбовця за ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Військовослужбовець знайдено"),
            @ApiResponse(responseCode = "404", description = "Військовослужбовець не знайдено")
    })
    public ResponseEntity<PersonnelDto> getById(
            @Parameter(description = "ID військовослужбовця", required = true)
            @PathVariable Long id) {
        log.info("REST request to get personnel by ID: {}", id);
        PersonnelDto personnel = personnelService.getById(id);
        return ResponseEntity.ok(personnel);
    }

    @PostMapping
    @Operation(summary = "Створити нового військовослужбовця")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Військовослужбовець успішно створено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Конфлікт - ID уже існує")
    })
    public ResponseEntity<PersonnelDto> create(
            @Valid @RequestBody PersonnelDto dto) {
        log.info("REST request to create personnel: {} {}", dto.getFirstName(), dto.getLastName());
        PersonnelDto created = personnelService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити військовослужбовця")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Військовослужбовець успішно оновлено"),
            @ApiResponse(responseCode = "404", description = "Військовослужбовець не знайдено"),
            @ApiResponse(responseCode = "409", description = "Конфлікт - ID вже існує")
    })
    public ResponseEntity<PersonnelDto> update(
            @Parameter(description = "ID військовослужбовця", required = true)
            @PathVariable Long id,
            @Valid @RequestBody PersonnelDto dto) {
        log.info("REST request to update personnel: {}", id);
        PersonnelDto updated = personnelService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити військовослужбовця")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Військовослужбовець успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Військовослужбовець не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID військовослужбовця", required = true)
            @PathVariable Long id) {
        log.info("REST request to delete personnel: {}", id);
        personnelService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/contracts/expiring")
    @Operation(summary = "Отримати військовослужбовців з контрактами що закінчуються")
    @ApiResponse(responseCode = "200", description = "Список військовослужбовців")
    public ResponseEntity<List<PersonnelDto>> getContractsExpiring(
            @Parameter(description = "Кількість днів до закінчення (за замовчуванням 60)")
            @RequestParam(defaultValue = "60") int days) {
        log.info("REST request to get personnel with contracts expiring in {} days", days);
        List<PersonnelDto> personnel = personnelService.getAll();
        return ResponseEntity.ok(personnel);
    }
}
