package ua.edu.viti.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.warehouse.dto.request.SupplyCategoryCreateDTO;
import ua.edu.viti.warehouse.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.warehouse.service.SupplyCategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/supply-categories")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Supply Categories", description = "API для управління категоріями матеріалів МТЗ")
public class SupplyCategoryController {

    private final SupplyCategoryService categoryService;

    @PostMapping
    @Operation(
            summary = "Створити нову категорію",
            description = "Створює нову категорію матеріалів. Код категорії має бути унікальним."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Категорія успішно створена"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних"),
            @ApiResponse(responseCode = "409", description = "Категорія з таким кодом вже існує")
    })
    public ResponseEntity<SupplyCategoryResponseDTO> create(
            @Valid @RequestBody SupplyCategoryCreateDTO createDTO) {

        log.info("REST request to create supply category: {}", createDTO);

        SupplyCategoryResponseDTO created = categoryService.create(createDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати категорію за ID",
            description = "Повертає детальну інформацію про категорію за її ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Категорія знайдена"),
            @ApiResponse(responseCode = "404", description = "Категорію не знайдено")
    })
    public ResponseEntity<SupplyCategoryResponseDTO> getById(@PathVariable Long id) {

        log.info("REST request to get supply category by ID: {}", id);

        SupplyCategoryResponseDTO category = categoryService.getById(id);

        return ResponseEntity.ok(category);
    }

    @GetMapping
    @Operation(
            summary = "Отримати список всіх категорій",
            description = "Повертає список всіх доступних категорій матеріалів"
    )
    @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    public ResponseEntity<List<SupplyCategoryResponseDTO>> getAll() {

        log.info("REST request to get all supply categories");

        List<SupplyCategoryResponseDTO> categories = categoryService.getAll();

        return ResponseEntity.ok(categories);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити категорію",
            description = "Оновлює інформацію про існуючу категорію"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Категорія успішно оновлена"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації"),
            @ApiResponse(responseCode = "404", description = "Категорію не знайдено"),
            @ApiResponse(responseCode = "409", description = "Категорія з таким кодом вже існує")
    })
    public ResponseEntity<SupplyCategoryResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody SupplyCategoryCreateDTO updateDTO) {

        log.info("REST request to update supply category {}: {}", id, updateDTO);

        SupplyCategoryResponseDTO updated = categoryService.update(id, updateDTO);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити категорію",
            description = "Видаляє категорію матеріалів з системи"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Категорія успішно видалена"),
            @ApiResponse(responseCode = "404", description = "Категорію не знайдено")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        log.info("REST request to delete supply category: {}", id);

        categoryService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
