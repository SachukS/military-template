package ua.edu.viti.military.controller;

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
import ua.edu.viti.military.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.military.dto.request.SupplyCategoryUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.military.service.SupplyCategoryService;
import ua.edu.viti.military.service.SupplyItemService;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/supply-categories")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Supply Categories", description = "API для управління категоріями матеріалів")
public class SupplyCategoryController {


    private final SupplyCategoryService categoryService;
    private final SupplyItemService itemService;


    @PostMapping
    @Operation(summary = "Створити категорію")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Категорію створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації")
    })
    public ResponseEntity<SupplyCategoryResponseDTO> create(@Valid @RequestBody SupplyCategoryCreateDTO dto) {
        log.info("REST request to create supply category: {}", dto.getName());
        SupplyCategoryResponseDTO created = categoryService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Отримати категорію за ID")
    public ResponseEntity<SupplyCategoryResponseDTO> getById(@Parameter(description = "ID категорії", required = true) @PathVariable Long id) {
        log.debug("REST request to get category by id {}", id);
        return ResponseEntity.ok(categoryService.getById(id));
    }


    @GetMapping
    @Operation(summary = "Отримати всі категорії")
    public ResponseEntity<List<SupplyCategoryResponseDTO>> getAll(@RequestParam(required = false) String name) {
        log.debug("REST request to get all categories, filter name={}", name);
        List<SupplyCategoryResponseDTO> all = categoryService.getAll();
        if (name != null && !name.isBlank()) {
            String q = name.toLowerCase().trim();
            all = all.stream()
                    .filter(c -> c.getName() != null && c.getName().toLowerCase().contains(q))
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(all);
    }


    @PutMapping("/{id}")
    @Operation(summary = "Оновити категорію")
    public ResponseEntity<SupplyCategoryResponseDTO> update(@PathVariable Long id,
                                                            @Valid @RequestBody SupplyCategoryUpdateDTO dto) {
        log.info("REST request to update category {}", id);
        return ResponseEntity.ok(categoryService.update(id, dto));
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити категорію")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Категорію видалено")})
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("REST request to delete category {}", id);
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/requiring-cold-storage")
    @Operation(summary = "Категорії, що потребують холодного зберігання")
    public ResponseEntity<List<SupplyCategoryResponseDTO>> requiringColdStorage() {
        log.info("REST request to get categories requiring cold storage");

        List<SupplyCategoryResponseDTO> filtered = categoryService.getAll().stream()
                .filter(Objects::nonNull)
                .toList();

        return ResponseEntity.ok(filtered);
    }
}