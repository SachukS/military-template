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
import ua.edu.viti.military.dto.request.PersonnelCreateDTO;
import ua.edu.viti.military.dto.request.PersonnelUpdateDTO;
import ua.edu.viti.military.dto.response.PersonnelResponseDTO;
import ua.edu.viti.military.entity.Rank;
import ua.edu.viti.military.entity.SecurityClearance;
import ua.edu.viti.military.service.PersonnelService;

import java.util.List;

@RestController
@RequestMapping("/api/personnel")
@Tag(name = "Personnel", description = "API для управління персоналом (військовослужбовцями)")
public class PersonnelController {

    private static final Logger log = LoggerFactory.getLogger(PersonnelController.class);

    private final PersonnelService personnelService;

    public PersonnelController(PersonnelService personnelService) {
        this.personnelService = personnelService;
    }

    @PostMapping
    @Operation(
            summary = "Створити нового військовослужбовця",
            description = "Створює нового військовослужбовця в системі. " +
                    "Перевіряє унікальність військового ID, валідність дат контракту."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Персонал успішно створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено"),
            @ApiResponse(responseCode = "409", description = "Персонал з таким військовим ID вже існує")
    })
    public ResponseEntity<PersonnelResponseDTO> create(
            @Valid @RequestBody PersonnelCreateDTO dto) {

        log.info("REST request to create personnel: {}", dto);

        PersonnelResponseDTO created = personnelService.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати персонал за ID",
            description = "Повертає детальну інформацію про військовослужбовця за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Персонал знайдено"),
            @ApiResponse(responseCode = "404", description = "Персонал не знайдено")
    })
    public ResponseEntity<PersonnelResponseDTO> getById(
            @Parameter(description = "ID персоналу", required = true)
            @PathVariable Long id) {

        log.info("REST request to get personnel by ID: {}", id);

        PersonnelResponseDTO personnel = personnelService.getById(id);

        return ResponseEntity.ok(personnel);
    }

    @GetMapping("/military-id/{militaryId}")
    @Operation(
            summary = "Отримати персонал за військовим ID",
            description = "Повертає детальну інформацію про військовослужбовця за його військовим ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Персонал знайдено"),
            @ApiResponse(responseCode = "404", description = "Персонал не знайдено")
    })
    public ResponseEntity<PersonnelResponseDTO> getByMilitaryId(
            @Parameter(description = "Військовий ID", required = true)
            @PathVariable String militaryId) {

        log.info("REST request to get personnel by military ID: {}", militaryId);

        PersonnelResponseDTO personnel = personnelService.getByMilitaryId(militaryId);

        return ResponseEntity.ok(personnel);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список персоналу",
            description = "Повертає список всіх військовослужбовців з можливістю фільтрації " +
                    "по підрозділу, званню та рівню допуску"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    })
    public ResponseEntity<List<PersonnelResponseDTO>> getAll(
            @Parameter(description = "Фільтр по ID підрозділу (опційно)")
            @RequestParam(required = false) Long unitId,

            @Parameter(description = "Фільтр по званню (опційно)")
            @RequestParam(required = false) Rank rank,

            @Parameter(description = "Фільтр по рівню допуску (опційно)")
            @RequestParam(required = false) SecurityClearance clearance) {

        log.info("REST request to get all personnel with unitId: {}, rank: {}, clearance: {}",
                unitId, rank, clearance);

        List<PersonnelResponseDTO> personnelList = personnelService.getAll(unitId, rank, clearance);

        return ResponseEntity.ok(personnelList);
    }

    @GetMapping("/contracts-expiring")
    @Operation(
            summary = "Персонал з контрактами що закінчуються",
            description = "Повертає список військовослужбовців з контрактами " +
                    "що закінчуються в найближчі N днів"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    })
    public ResponseEntity<List<PersonnelResponseDTO>> getContractsExpiring(
            @Parameter(description = "Кількість днів (за замовчуванням 60)")
            @RequestParam(defaultValue = "60") int days) {

        log.info("REST request to get personnel with contracts expiring in {} days", days);

        List<PersonnelResponseDTO> personnelList = personnelService.findContractsExpiringSoon(days);

        return ResponseEntity.ok(personnelList);
    }

    @GetMapping("/search")
    @Operation(
            summary = "Пошук персоналу по спеціалізації",
            description = "Повертає список військовослужбовців за ключовим словом в спеціалізації (ВОС)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    })
    public ResponseEntity<List<PersonnelResponseDTO>> searchBySpecialization(
            @Parameter(description = "Ключове слово для пошуку в спеціалізації", required = true)
            @RequestParam String specialization) {

        log.info("REST request to search personnel by specialization: {}", specialization);

        List<PersonnelResponseDTO> personnelList = personnelService.findBySpecialization(specialization);

        return ResponseEntity.ok(personnelList);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити персонал",
            description = "Оновлює інформацію про існуючого військовослужбовця. " +
                    "Оновлюються тільки передані поля."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Персонал успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації або бізнес-логіки"),
            @ApiResponse(responseCode = "404", description = "Персонал не знайдено")
    })
    public ResponseEntity<PersonnelResponseDTO> update(
            @Parameter(description = "ID персоналу", required = true)
            @PathVariable Long id,
            @Valid @RequestBody PersonnelUpdateDTO dto) {

        log.info("REST request to update personnel {}: {}", id, dto);

        PersonnelResponseDTO updated = personnelService.update(id, dto);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити персонал",
            description = "Видаляє військовослужбовця з системи"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Персонал успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Персонал не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID персоналу", required = true)
            @PathVariable Long id) {

        log.info("REST request to delete personnel: {}", id);

        personnelService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
