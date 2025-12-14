package ua.edu.viti.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.warehouse.dto.request.WarehouseCreateDTO;
import ua.edu.viti.warehouse.dto.request.WarehouseUpdateDTO;
import ua.edu.viti.warehouse.dto.response.WarehouseResponseDTO;
import ua.edu.viti.warehouse.service.WarehouseService;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Warehouses", description = "API для управління складами")
public class WarehouseController {

    private final WarehouseService warehouseService;

    @PostMapping
    @Operation(
            summary = "Створити новий склад",
            description = "Створює новий склад в системі. Код складу має бути унікальним."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Склад успішно створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних"),
            @ApiResponse(responseCode = "409", description = "Склад з таким кодом вже існує")
    })
    public ResponseEntity<WarehouseResponseDTO> create(
            @Valid @RequestBody WarehouseCreateDTO createDTO) {

        log.info("REST request to create warehouse: {}", createDTO);

        WarehouseResponseDTO created = warehouseService.create(createDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати склад за ID",
            description = "Повертає детальну інформацію про склад за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Склад знайдено"),
            @ApiResponse(responseCode = "404", description = "Склад не знайдено")
    })
    public ResponseEntity<WarehouseResponseDTO> getById(
            @Parameter(description = "ID складу", required = true)
            @PathVariable Long id) {

        log.info("REST request to get warehouse by ID: {}", id);

        WarehouseResponseDTO warehouse = warehouseService.getById(id);

        return ResponseEntity.ok(warehouse);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список всіх складів",
            description = "Повертає список всіх доступних складів"
    )
    @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    public ResponseEntity<List<WarehouseResponseDTO>> getAll() {

        log.info("REST request to get all warehouses");

        List<WarehouseResponseDTO> warehouses = warehouseService.getAll();

        return ResponseEntity.ok(warehouses);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити склад",
            description = "Оновлює інформацію про існуючий склад. Оновлюються тільки передані поля."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Склад успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації"),
            @ApiResponse(responseCode = "404", description = "Склад не знайдено")
    })
    public ResponseEntity<WarehouseResponseDTO> update(
            @Parameter(description = "ID складу", required = true)
            @PathVariable Long id,

            @Valid @RequestBody WarehouseUpdateDTO updateDTO) {

        log.info("REST request to update warehouse {}: {}", id, updateDTO);

        WarehouseResponseDTO updated = warehouseService.update(id, updateDTO);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити склад",
            description = "Видаляє склад з системи"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Склад успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Склад не знайдено")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID складу", required = true)
            @PathVariable Long id) {

        log.info("REST request to delete warehouse: {}", id);

        warehouseService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
