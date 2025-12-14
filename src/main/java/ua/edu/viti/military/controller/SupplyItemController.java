package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.military.dto.request.SupplyItemUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.military.entity.ItemStatus;
import ua.edu.viti.military.service.SupplyItemService;
import ua.edu.viti.military.validation.OnCreate;
import ua.edu.viti.military.validation.OnUpdate;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/supply-items")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Supply Items", description = "API для управління матеріалами")
class SupplyItemController {


    private final SupplyItemService itemService;


    @PostMapping
    @Operation(summary = "Створити новий матеріал", description = "Створює новий матеріал в системі.")
    public ResponseEntity<SupplyItemResponseDTO> create(
            @Validated(OnCreate.class) @RequestBody SupplyItemCreateDTO dto) {

        log.info("REST request to create supply item: {}", dto.getName());

        SupplyItemResponseDTO created = itemService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }



    @GetMapping("/{id}")
    @Operation(summary = "Отримати матеріал за ID")
    public ResponseEntity<SupplyItemResponseDTO> getById(@PathVariable Long id) {
        log.debug("REST request to get supply item by ID: {}", id);
        return ResponseEntity.ok(itemService.getById(id));
    }


    @GetMapping
    @Operation(summary = "Отримати список матеріалів", description = "Повертає список з можливістю фільтрації")
    public ResponseEntity<List<SupplyItemResponseDTO>> getAll(
            @RequestParam(required = false) ItemStatus status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long warehouseId,
            @RequestParam(required = false) String name) {


        log.debug("REST request to get all items status={}, categoryId={}, warehouseId={}, name={}", status, categoryId, warehouseId, name);


// Якщо задані специфічні фільтри — делегуємо в сервіс
        if (status != null) return ResponseEntity.ok(itemService.getByStatus(status));
        if (categoryId != null) return ResponseEntity.ok(itemService.getByCategory(categoryId));
        if (warehouseId != null) return ResponseEntity.ok(itemService.getByWarehouse(warehouseId));


        List<SupplyItemResponseDTO> all = itemService.getAll(null,null);
        if (name != null && !name.isBlank()) {
            String q = name.toLowerCase().trim();
            all = all.stream().filter(i -> i.getName() != null && i.getName().toLowerCase().contains(q)).collect(Collectors.toList());
        }
        return ResponseEntity.ok(all);
    }


    @PutMapping("/{id}")
    public ResponseEntity<SupplyItemResponseDTO> update(
            @PathVariable Long id,
            @Validated(OnUpdate.class) @RequestBody SupplyItemUpdateDTO dto) {

        SupplyItemResponseDTO updated = itemService.update(id, dto);
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити матеріал")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("REST request to delete supply item {}", id);
        itemService.delete(id);
        return ResponseEntity.noContent().build();
    }


// Спеціальні endpoints


    @GetMapping("/expiring-soon")
    @Operation(summary = "Матеріали з терміном що закінчується")
    public ResponseEntity<List<SupplyItemResponseDTO>> expiringSoon(@RequestParam(defaultValue = "30") int days) {
        log.info("REST request to get items expiring in {} days", days);
        LocalDate cutoff = LocalDate.now().plusDays(days);
        List<SupplyItemResponseDTO> items = itemService.getExpiredBefore(cutoff);
        return ResponseEntity.ok(items);
    }


    @GetMapping("/low-stock")
    @Operation(summary = "Матеріали з низьким залишком")
    public ResponseEntity<List<SupplyItemResponseDTO>> lowStock(@RequestParam(defaultValue = "10") Integer threshold) {
        log.info("REST request to get items with quantity < {}", threshold);
        return ResponseEntity.ok(itemService.getLowStock(threshold));
    }


    @GetMapping("/by-category/{categoryId}")
    @Operation(summary = "Матеріали певної категорії")
    public ResponseEntity<List<SupplyItemResponseDTO>> byCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(itemService.getByCategory(categoryId));
    }


    @GetMapping("/by-warehouse/{warehouseId}")
    @Operation(summary = "Матеріали на вказаному складі")
    public ResponseEntity<List<SupplyItemResponseDTO>> byWarehouse(@PathVariable Long warehouseId) {
        return ResponseEntity.ok(itemService.getByWarehouse(warehouseId));
    }


}