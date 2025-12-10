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
}
