package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.DriverCreateDTO;
import ua.edu.viti.military.dto.response.DriverResponseDTO;
import ua.edu.viti.military.service.DriverService;
import java.util.List;

@RestController
@RequestMapping("/api/drivers")
@Tag(name = "Drivers", description = "API для управління водіями")
public class DriverController {
    private final DriverService driverService;
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }
    @PostMapping
    @Operation(summary = "Створити водія")
    public ResponseEntity<DriverResponseDTO> create(@Valid @RequestBody DriverCreateDTO dto) {
        DriverResponseDTO created = driverService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Отримати водія за ID")
    public ResponseEntity<DriverResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(driverService.getById(id));
    }
    @GetMapping
    @Operation(summary = "Отримати всіх водіїв")
    public ResponseEntity<List<DriverResponseDTO>> getAll() {
        return ResponseEntity.ok(driverService.getAll());
    }
    @PutMapping("/{id}")
    @Operation(summary = "Оновити водія")
    public ResponseEntity<DriverResponseDTO> update(@PathVariable Long id, @Valid @RequestBody DriverCreateDTO dto) {
        return ResponseEntity.ok(driverService.update(id, dto));
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити водія")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        driverService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
