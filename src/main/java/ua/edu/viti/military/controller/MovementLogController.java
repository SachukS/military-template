package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.MovementLogDto;
import ua.edu.viti.military.model.entity.MovementLog;
import ua.edu.viti.military.service.MovementLogService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST контролер для управління логуванням переміщень персоналу
 */
@RestController
@RequestMapping("/api/movement-log")
@RequiredArgsConstructor
@Tag(name = "Movement Log", description = "Управління переміщеннями персоналу та аудит")
public class MovementLogController {

    private static final Logger log = LoggerFactory.getLogger(MovementLogController.class);

    private final MovementLogService movementLogService;

    /**
     * Отримати всі записи про переміщення
     */
    @GetMapping
    @Operation(summary = "Отримати всі записи про переміщення")
    @ApiResponse(responseCode = "200", description = "Список переміщень отримано успішно")
    public ResponseEntity<List<MovementLogDto>> getAll() {
        log.debug("GET /api/movement-log - отримання всіх переміщень");
        List<MovementLogDto> movements = movementLogService.getAll()
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(movements);
    }

    /**
     * Отримати запис про переміщення за ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Отримати запис про переміщення за ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Запис отримано успішно"),
        @ApiResponse(responseCode = "404", description = "Запис не знайдено")
    })
    public ResponseEntity<MovementLogDto> getById(
        @Parameter(description = "ID запису про переміщення")
        @PathVariable Long id
    ) {
        log.debug("GET /api/movement-log/{} - отримання переміщення", id);
        MovementLog movement = movementLogService.getById(id);
        return ResponseEntity.ok(toDto(movement));
    }

    /**
     * Отримати переміщення конкретного персоналу
     */
    @GetMapping("/personnel/{personnelId}")
    @Operation(summary = "Отримати історію переміщень персоналу")
    @ApiResponse(responseCode = "200", description = "Історія отримана успішно")
    public ResponseEntity<List<MovementLogDto>> getPersonnelMovements(
        @Parameter(description = "ID персоналу")
        @PathVariable Long personnelId
    ) {
        log.debug("GET /api/movement-log/personnel/{} - отримання переміщень персоналу", personnelId);
        List<MovementLogDto> movements = movementLogService.getPersonnelMovements(personnelId)
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(movements);
    }

    /**
     * Отримати переміщення з певного підрозділу
     */
    @GetMapping("/from-unit/{unitId}")
    @Operation(summary = "Отримати всі переміщення з підрозділу")
    @ApiResponse(responseCode = "200", description = "Список отримано успішно")
    public ResponseEntity<List<MovementLogDto>> getMovementsFromUnit(
        @Parameter(description = "ID підрозділу")
        @PathVariable Long unitId
    ) {
        log.debug("GET /api/movement-log/from-unit/{} - отримання переміщень з підрозділу", unitId);
        List<MovementLogDto> movements = movementLogService.getMovementsFromUnit(unitId)
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(movements);
    }

    /**
     * Отримати переміщення в певний підрозділ
     */
    @GetMapping("/to-unit/{unitId}")
    @Operation(summary = "Отримати всі переміщення до підрозділу")
    @ApiResponse(responseCode = "200", description = "Список отримано успішно")
    public ResponseEntity<List<MovementLogDto>> getMovementsToUnit(
        @Parameter(description = "ID підрозділу")
        @PathVariable Long unitId
    ) {
        log.debug("GET /api/movement-log/to-unit/{} - отримання переміщень до підрозділу", unitId);
        List<MovementLogDto> movements = movementLogService.getMovementsToUnit(unitId)
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(movements);
    }

    /**
     * Отримати переміщення за типом
     */
    @GetMapping("/type/{type}")
    @Operation(summary = "Отримати переміщення за типом (ASSIGNMENT, TRANSFER, PROMOTION, DISCHARGE)")
    @ApiResponse(responseCode = "200", description = "Список отримано успішно")
    public ResponseEntity<List<MovementLogDto>> getMovementsByType(
        @Parameter(description = "Тип переміщення")
        @PathVariable MovementLog.MovementType type
    ) {
        log.debug("GET /api/movement-log/type/{} - отримання переміщень типу", type);
        List<MovementLogDto> movements = movementLogService.getMovementsByType(type)
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(movements);
    }

    /**
     * Отримати переміщення в діапазоні дат
     */
    @GetMapping("/date-range")
    @Operation(summary = "Отримати переміщення між двома датами")
    @ApiResponse(responseCode = "200", description = "Список отримано успішно")
    public ResponseEntity<List<MovementLogDto>> getMovementsBetweenDates(
        @Parameter(description = "Дата початку (yyyy-MM-dd HH:mm:ss)")
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startDate,
        @Parameter(description = "Дата закінчення (yyyy-MM-dd HH:mm:ss)")
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endDate
    ) {
        log.debug("GET /api/movement-log/date-range - отримання переміщень з {} до {}", startDate, endDate);
        List<MovementLogDto> movements = movementLogService.getMovementsBetweenDates(startDate, endDate)
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(movements);
    }

    /**
     * Зареєструвати назначення персоналу
     */
    @PostMapping("/assignment")
    @Operation(summary = "Зареєструвати назначення персоналу на посаду")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Запис створено успішно"),
        @ApiResponse(responseCode = "404", description = "Персонал або підрозділ не знайдено")
    })
    public ResponseEntity<MovementLogDto> recordAssignment(
        @Parameter(description = "ID персоналу") @RequestParam Long personnelId,
        @Parameter(description = "ID підрозділу") @RequestParam Long toUnitId,
        @Parameter(description = "Причина назначення") @RequestParam(required = false) String reason,
        @Parameter(description = "Хто записав (ПІБ)") @RequestParam String createdBy
    ) {
        log.info("POST /api/movement-log/assignment - реєстрація назначення персоналу");
        MovementLog movement = movementLogService.recordAssignment(
            personnelId, toUnitId, reason, createdBy
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(movement));
    }

    /**
     * Зареєструвати передислокацію
     */
    @PostMapping("/transfer")
    @Operation(summary = "Зареєструвати передислокацію між підрозділами")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Запис створено успішно"),
        @ApiResponse(responseCode = "404", description = "Персонал або підрозділ не знайдено")
    })
    public ResponseEntity<MovementLogDto> recordTransfer(
        @Parameter(description = "ID персоналу") @RequestParam Long personnelId,
        @Parameter(description = "ID підрозділу з якого") @RequestParam Long fromUnitId,
        @Parameter(description = "ID підрозділу до якого") @RequestParam Long toUnitId,
        @Parameter(description = "Причина передислокації") @RequestParam(required = false) String reason,
        @Parameter(description = "Хто записав (ПІБ)") @RequestParam String createdBy
    ) {
        log.info("POST /api/movement-log/transfer - реєстрація передислокації");
        MovementLog movement = movementLogService.recordTransfer(
            personnelId, fromUnitId, toUnitId, reason, createdBy
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(movement));
    }

    /**
     * Зареєструвати просування по службі
     */
    @PostMapping("/promotion")
    @Operation(summary = "Зареєструвати просування по службі")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Запис створено успішно"),
        @ApiResponse(responseCode = "404", description = "Персонал не знайдено")
    })
    public ResponseEntity<MovementLogDto> recordPromotion(
        @Parameter(description = "ID персоналу") @RequestParam Long personnelId,
        @Parameter(description = "Причина просування") @RequestParam(required = false) String reason,
        @Parameter(description = "Хто записав (ПІБ)") @RequestParam String createdBy
    ) {
        log.info("POST /api/movement-log/promotion - реєстрація просування");
        MovementLog movement = movementLogService.recordPromotion(
            personnelId, reason, createdBy
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(movement));
    }

    /**
     * Зареєструвати звільнення зі служби
     */
    @PostMapping("/discharge")
    @Operation(summary = "Зареєструвати звільнення зі служби")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Запис створено успішно"),
        @ApiResponse(responseCode = "404", description = "Персонал не знайдено")
    })
    public ResponseEntity<MovementLogDto> recordDischarge(
        @Parameter(description = "ID персоналу") @RequestParam Long personnelId,
        @Parameter(description = "Причина звільнення") @RequestParam(required = false) String reason,
        @Parameter(description = "Хто записав (ПІБ)") @RequestParam String createdBy
    ) {
        log.info("POST /api/movement-log/discharge - реєстрація звільнення");
        MovementLog movement = movementLogService.recordDischarge(
            personnelId, reason, createdBy
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(movement));
    }

    /**
     * Отримати кількість переміщень за поточний місяць
     */
    @GetMapping("/statistics/month")
    @Operation(summary = "Отримати статистику переміщень за поточний місяць")
    @ApiResponse(responseCode = "200", description = "Статистика отримана успішно")
    public ResponseEntity<Long> getMovementsThisMonth() {
        log.debug("GET /api/movement-log/statistics/month");
        long count = movementLogService.getMovementsThisMonth();
        return ResponseEntity.ok(count);
    }

    /**
     * Конвертувати Entity в DTO
     */
    private MovementLogDto toDto(MovementLog movement) {
        return MovementLogDto.builder()
            .id(movement.getId())
            .personnelId(movement.getPersonnel().getId())
            .personnelName(movement.getPersonnel().getFirstName() + " " 
                + movement.getPersonnel().getLastName())
            .fromUnitId(movement.getFromUnit() != null ? movement.getFromUnit().getId() : null)
            .fromUnitName(movement.getFromUnit() != null ? movement.getFromUnit().getName() : null)
            .toUnitId(movement.getToUnit() != null ? movement.getToUnit().getId() : null)
            .toUnitName(movement.getToUnit() != null ? movement.getToUnit().getName() : null)
            .movementDate(movement.getMovementDate())
            .movementType(movement.getMovementType().toString())
            .reason(movement.getReason())
            .createdBy(movement.getCreatedBy())
            .createdAt(movement.getCreatedAt())
            .build();
    }
}
