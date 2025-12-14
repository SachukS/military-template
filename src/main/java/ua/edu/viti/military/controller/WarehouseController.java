package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.WarehouseCreateDTO;
import ua.edu.viti.military.dto.request.WarehouseUpdateDTO;
import ua.edu.viti.military.dto.response.WarehouseResponseDTO;
import ua.edu.viti.military.service.SupplyItemService;
import ua.edu.viti.military.service.WarehouseService;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Warehouses", description = "API для управління складами")
class WarehouseController {


    private final WarehouseService warehouseService;
    private final SupplyItemService itemService;


    @PostMapping
    @Operation(summary = "Створити склад")
    public ResponseEntity<WarehouseResponseDTO> create(@Valid @RequestBody WarehouseCreateDTO dto) {
        log.info("REST request to create warehouse: {}", dto.getName());
        WarehouseResponseDTO created = warehouseService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Отримати склад за ID")
    public ResponseEntity<WarehouseResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(warehouseService.getById(id));
    }


    @GetMapping
    @Operation(summary = "Отримати всі склади")
    public ResponseEntity<List<WarehouseResponseDTO>> getAll(@RequestParam(required = false) Boolean hasRefrigeration) {
        log.debug("REST request to get all warehouses, hasRefrigeration={}", hasRefrigeration);
        if (hasRefrigeration != null) {
            return ResponseEntity.ok(warehouseService.getAllWithRefrigeration(hasRefrigeration));
        }
        return ResponseEntity.ok(warehouseService.getAll());
    }


    @PutMapping("/{id}")
    @Operation(summary = "Оновити склад")
    public ResponseEntity<WarehouseResponseDTO> update(@PathVariable Long id, @Valid @RequestBody WarehouseUpdateDTO dto) {
        log.info("REST request to update warehouse {}", id);
        return ResponseEntity.ok(warehouseService.update(id, dto));
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити склад")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("REST request to delete warehouse {}", id);
        warehouseService.delete(id);
        return ResponseEntity.noContent().build();
    }


// Доп. endpoints


    @GetMapping("/overcapacity")
    @Operation(summary = "Склади що перевантажені (currentOccupancy > 90%)")
    public ResponseEntity<List<WarehouseResponseDTO>> overcapacity(@RequestParam(defaultValue = "90") int thresholdPercent) {
        log.info("REST request to get warehouses over {}% occupancy", thresholdPercent);
        List<WarehouseResponseDTO> all = warehouseService.getAll();
        List<WarehouseResponseDTO> filtered = all.stream()
                .filter(w -> w.getCurrentOccupancy() != null && w.getCurrentOccupancy() > thresholdPercent)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtered);
    }
}