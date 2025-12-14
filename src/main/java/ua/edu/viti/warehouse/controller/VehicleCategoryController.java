package ua.edu.viti.warehouse.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.warehouse.dto.request.VehicleCategoryCreateDTO;
import ua.edu.viti.warehouse.dto.response.VehicleCategoryResponseDTO;
import ua.edu.viti.warehouse.exception.ErrorResponse;
import ua.edu.viti.warehouse.service.VehicleCategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicle-categories")
@RequiredArgsConstructor
@Slf4j
@Tag(
        name = "Vehicle Categories",
        description = "API для управління категоріями військового транспорту. " +
                "Дозволяє створювати, переглядати, оновлювати та видаляти категорії."
)
public class VehicleCategoryController {

    private final VehicleCategoryService categoryService;

    @PostMapping
    @Operation(
            summary = "Створити нову категорію",
            description = "Створює нову категорію військового транспорту. " +
                    "Перевіряє унікальність назви та коду."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Категорія успішно створена",
                    content = @Content(schema = @Schema(implementation = VehicleCategoryResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Категорія з такою назвою або кодом вже існує",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<VehicleCategoryResponseDTO> create(
            @Valid @RequestBody VehicleCategoryCreateDTO createDTO) {

        log.info("REST request to create vehicle category: {}", createDTO.getName());
        VehicleCategoryResponseDTO created = categoryService.create(createDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Отримати категорію за ID",
            description = "Повертає детальну інформацію про категорію за її ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Категорія успішно отримана",
                    content = @Content(schema = @Schema(implementation = VehicleCategoryResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Категорія не знайдена",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<VehicleCategoryResponseDTO> getById(
            @Parameter(description = "ID категорії", required = true, example = "1")
            @PathVariable Long id) {

        log.info("REST request to get vehicle category by ID: {}", id);
        VehicleCategoryResponseDTO category = categoryService.getById(id);
        return ResponseEntity.ok(category);
    }

    @GetMapping
    @Operation(
            summary = "Отримати всі категорії",
            description = "Повертає список усіх категорій військового транспорту"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Список категорій успішно отримано",
            content = @Content(schema = @Schema(implementation = VehicleCategoryResponseDTO.class))
    )
    public ResponseEntity<List<VehicleCategoryResponseDTO>> getAll() {

        log.info("REST request to get all vehicle categories");
        List<VehicleCategoryResponseDTO> categories = categoryService.getAll();
        return ResponseEntity.ok(categories);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Оновити категорію",
            description = "Оновлює інформацію про існуючу категорію"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Категорія успішно оновлена",
                    content = @Content(schema = @Schema(implementation = VehicleCategoryResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Категорія не знайдена",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Нова назва або код порушує унікальність",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<VehicleCategoryResponseDTO> update(
            @Parameter(description = "ID категорії", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody VehicleCategoryCreateDTO createDTO) {

        log.info("REST request to update vehicle category {}: {}", id, createDTO.getName());
        VehicleCategoryResponseDTO updated = categoryService.update(id, createDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Видалити категорію",
            description = "Видаляє категорію з системи"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Категорія успішно видалена"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Категорія не знайдена",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID категорії", required = true, example = "1")
            @PathVariable Long id) {

        log.info("REST request to delete vehicle category: {}", id);
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
