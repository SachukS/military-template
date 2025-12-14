package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.military.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.military.service.SupplyItemService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/supply-items")
@RequiredArgsConstructor
@Tag(name = "2. Матеріали та Запаси")
public class SupplyItemController {
    private final SupplyItemService itemService;

    @PostMapping
    @Operation(summary = "Прийняти матеріал на склад")
    public ResponseEntity<SupplyItemResponseDTO> create(@Valid @RequestBody SupplyItemCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.create(dto));
    }

    @GetMapping
    @Operation(summary = "Отримати всі матеріали")
    public ResponseEntity<List<SupplyItemResponseDTO>> getAll() {
        return ResponseEntity.ok(itemService.getAll());
    }


    @GetMapping("/")
    @Operation(summary = "Отримати матеріал за ID")
public ResponseEntity<SupplyItemResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getById(id));
    }



    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані про матеріал")
    public ResponseEntity<SupplyItemResponseDTO> update(@PathVariable Long id, @Valid @RequestBody SupplyItemCreateDTO dto) {
        return ResponseEntity.ok(itemService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Списати (видалити) матеріал")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
