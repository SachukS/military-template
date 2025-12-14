package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.MovementRequestDTO;
import ua.edu.viti.military.dto.response.MovementResponseDTO;
import ua.edu.viti.military.service.SupplyMovementService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Supply Movements", description = "API для операцій з матеріалами")
public class SupplyMovementController {

    private final SupplyMovementService movementService;

    @PostMapping("/issue")
    @PreAuthorize("hasAnyRole('ADMIN', 'OPERATOR')")  // Тільки ADMIN або OPERATOR
    @Operation(summary = "Видати матеріали")
    public ResponseEntity<MovementResponseDTO> issueItem(@Valid @RequestBody MovementRequestDTO dto) {
        MovementResponseDTO movement = movementService.issueItem(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(movement);
    }

    @PostMapping("/return")
    @Operation(summary = "Повернути матеріали")
    public ResponseEntity<MovementResponseDTO> returnItem(
            @Valid @RequestBody MovementRequestDTO dto) {

        MovementResponseDTO movement = movementService.returnItem(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(movement);
    }

    @PostMapping("/write-off")
    @PreAuthorize("hasRole('ADMIN')")  // Тільки ADMIN
    @Operation(summary = "Списати матеріали")
    public ResponseEntity<MovementResponseDTO> writeOffItem(@Valid @RequestBody MovementRequestDTO dto) {
        MovementResponseDTO movement = movementService.writeOffItem(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(movement);
    }

    @GetMapping("/item/{itemId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'OPERATOR', 'VIEWER')")  // Всі авторизовані
    @Operation(summary = "Історія операцій")
    public ResponseEntity<List<MovementResponseDTO>> getItemHistory(@PathVariable Long itemId) {
        List<MovementResponseDTO> history = movementService.getItemHistory(itemId);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/statistics/issued")
    @Operation(summary = "Статистика виданих матеріалів за період")
    public ResponseEntity<Integer> getIssuedQuantity(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime start,

            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime end) {

        Integer total = movementService.calculateIssuedQuantity(start, end);
        return ResponseEntity.ok(total);
    }
}