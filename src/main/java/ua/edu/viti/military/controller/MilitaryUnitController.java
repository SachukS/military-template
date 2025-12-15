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
import ua.edu.viti.military.dto.request.MilitaryUnitCreateDTO;
import ua.edu.viti.military.dto.request.MilitaryUnitUpdateDTO;
import ua.edu.viti.military.dto.response.MilitaryUnitResponseDTO;
import ua.edu.viti.military.service.MilitaryUnitService;

import java.util.List;

@RestController
@RequestMapping("/api/military-units")
@Tag(name = "Military Units", description = "API для управління військовими підрозділами")
public class MilitaryUnitController {

    private static final Logger log = LoggerFactory.getLogger(MilitaryUnitController.class);

    private final MilitaryUnitService militaryUnitService;

    public MilitaryUnitController(MilitaryUnitService militaryUnitService) {
        this.militaryUnitService = militaryUnitService;
    }

    @PostMapping
    @Operation(
            summary = "Створити новий підрозділ",
            description = "Створює новий військовий підрозділ в системі. " +
                    "Перевіряє унікальність коду, існування типу підрозділу та батьківського підрозділу."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Підрозділ успішно створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних"),
            @ApiResponse(responseCode = "404", description = "Тип підрозділу або батьківський підрозділ не знайдено"),
            @ApiResponse(responseCode = "409", description = "Підрозділ з таким кодом вже існує")
    })
    public ResponseEntity<MilitaryUnitResponseDTO> create(
            @Valid @RequestBody MilitaryUnitCreateDTO dto) {

        log.info("REST request to create military unit: {}", dto);

        MilitaryUnitResponseDTO created = militaryUnitService.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати підрозділ за ID",
            description = "Повертає детальну інформацію про підрозділ за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Підрозділ знайдено"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено")
    })
    public ResponseEntity<MilitaryUnitResponseDTO> getById(
            @Parameter(description = "ID підрозділу", required = true)
            @PathVariable Long id) {

        log.info("REST request to get military unit by ID: {}", id);

        MilitaryUnitResponseDTO unit = militaryUnitService.getById(id);

        return ResponseEntity.ok(unit);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список підрозділів",
            description = "Повертає список всіх підрозділів з можливістю фільтрації " +
                    "по типу підрозділу та батьківському підрозділу"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    })
    public ResponseEntity<List<MilitaryUnitResponseDTO>> getAll(
            @Parameter(description = "Фільтр по ID типу підрозділу (опційно)")
            @RequestParam(required = false) Long unitTypeId,

            @Parameter(description = "Фільтр по ID батьківського підрозділу (опційно)")
            @RequestParam(required = false) Long parentUnitId) {

        log.info("REST request to get all military units with unitTypeId: {}, parentUnitId: {}",
                unitTypeId, parentUnitId);

        List<MilitaryUnitResponseDTO> units = militaryUnitService.getAll(unitTypeId, parentUnitId);

        return ResponseEntity.ok(units);
    }

    @GetMapping("/top-level")
    @Operation(
            summary = "Отримати підрозділи верхнього рівня",
            description = "Повертає список підрозділів що не мають батьківського підрозділу"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    })
    public ResponseEntity<List<MilitaryUnitResponseDTO>> getTopLevelUnits() {

        log.info("REST request to get top level military units");

        List<MilitaryUnitResponseDTO> units = militaryUnitService.getTopLevelUnits();

        return ResponseEntity.ok(units);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити підрозділ",
            description = "Оновлює інформацію про існуючий підрозділ. " +
                    "Оновлюються тільки передані поля."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Підрозділ успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації"),
            @ApiResponse(responseCode = "404", description = "Підрозділ не знайдено")
    })
    public ResponseEntity<MilitaryUnitResponseDTO> update(
            @Parameter(description = "ID підрозділу", required = true)
            @PathVariable Long id,
            @Valid @RequestBody MilitaryUnitUpdateDTO dto) {

        log.info("REST request to update military unit {}: {}", id, dto);

        MilitaryUnitResponseDTO updated = militaryUnitService.update(id, dto);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити підрозділ",
            description = "Видаляє підрозділ з системи"
    )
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
