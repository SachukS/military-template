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
import ua.edu.viti.military.dto.request.PersonnelRequest;
import ua.edu.viti.military.dto.response.PersonnelResponse;
import ua.edu.viti.military.entity.Rank;
import ua.edu.viti.military.entity.SecurityClearance;
import ua.edu.viti.military.service.PersonnelService;

import java.util.List;

@RestController
@RequestMapping("/api/personnel")
@RequiredArgsConstructor
@Tag(name = "Personnel", description = "API для управління військовослужбовцями")
public class PersonnelController {

    private final PersonnelService personnelService;

    @PostMapping
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN', 'COMMANDER', 'HR')")
    @Operation(summary = "Створити нового військовослужбовця")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Військовослужбовця успішно створено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані або бізнес-правило порушено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено"),
            @ApiResponse(responseCode = "409", description = "Військовослужбовець з таким ID/email вже існує")
    })
    public ResponseEntity<PersonnelResponse> create(@Valid @RequestBody PersonnelRequest request) {
        PersonnelResponse response = personnelService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Отримати всіх військовослужбовців")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<PersonnelResponse>> findAll() {
        List<PersonnelResponse> response = personnelService.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати військовослужбовця за ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Військовослужбовця знайдено"),
            @ApiResponse(responseCode = "404", description = "Військовослужбовця не знайдено")
    })
    public ResponseEntity<PersonnelResponse> findById(
            @Parameter(description = "ID військовослужбовця") @PathVariable Long id) {
        PersonnelResponse response = personnelService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/military-id/{militaryId}")
    @Operation(summary = "Отримати військовослужбовця за військовим ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Військовослужбовця знайдено"),
            @ApiResponse(responseCode = "404", description = "Військовослужбовця не знайдено")
    })
    public ResponseEntity<PersonnelResponse> findByMilitaryId(
            @Parameter(description = "Військовий ID") @PathVariable String militaryId) {
        PersonnelResponse response = personnelService.findByMilitaryId(militaryId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/rank/{rank}")
    @Operation(summary = "Отримати військовослужбовців за званням")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<PersonnelResponse>> findByRank(
            @Parameter(description = "Звання") @PathVariable Rank rank) {
        List<PersonnelResponse> response = personnelService.findByRank(rank);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/unit/{unitId}")
    @Operation(summary = "Отримати військовослужбовців за підрозділом")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<PersonnelResponse>> findByUnit(
            @Parameter(description = "ID підрозділу") @PathVariable Long unitId) {
        List<PersonnelResponse> response = personnelService.findByUnitId(unitId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/clearance/{clearance}")
    @Operation(summary = "Отримати військовослужбовців за рівнем допуску")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<PersonnelResponse>> findBySecurityClearance(
            @Parameter(description = "Рівень допуску") @PathVariable SecurityClearance clearance) {
        List<PersonnelResponse> response = personnelService.findBySecurityClearance(clearance);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/unassigned")
    @Operation(summary = "Отримати непризначених військовослужбовців")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<PersonnelResponse>> findUnassigned() {
        List<PersonnelResponse> response = personnelService.findUnassigned();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/contract-ending")
    @Operation(summary = "Отримати військовослужбовців з контрактом, що закінчується")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<PersonnelResponse>> findContractEndingSoon(
            @Parameter(description = "Кількість днів") @RequestParam(defaultValue = "30") int daysAhead) {
        List<PersonnelResponse> response = personnelService.findContractEndingSoon(daysAhead);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    @Operation(summary = "Пошук військовослужбовців за прізвищем")
    @ApiResponse(responseCode = "200", description = "Успішно отримано список")
    public ResponseEntity<List<PersonnelResponse>> searchByLastName(
            @Parameter(description = "Прізвище (або частина)") @RequestParam String lastName) {
        List<PersonnelResponse> response = personnelService.searchByLastName(lastName);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN', 'COMMANDER', 'HR')")
    @Operation(summary = "Оновити військовослужбовця")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Військовослужбовця успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Невалідні дані або бізнес-правило порушено"),
            @ApiResponse(responseCode = "404", description = "Військовослужбовця/підрозділ не знайдено"),
            @ApiResponse(responseCode = "409", description = "Військовослужбовець з таким ID/email вже існує")
    })
    public ResponseEntity<PersonnelResponse> update(
            @Parameter(description = "ID військовослужбовця") @PathVariable Long id,
            @Valid @RequestBody PersonnelRequest request) {
        PersonnelResponse response = personnelService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN', 'COMMANDER', 'HR')")
    @Operation(summary = "Видалити військовослужбовця")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Військовослужбовця успішно видалено"),
            @ApiResponse(responseCode = "400", description = "Неможливо видалити командира підрозділу"),
            @ApiResponse(responseCode = "404", description = "Військовослужбовця не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID військовослужбовця") @PathVariable Long id) {
        personnelService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
