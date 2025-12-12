package ua.edu.viti.military.controller;
import org.springframework.lang.NonNull;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.VehicleCreateDTO;
import ua.edu.viti.military.dto.request.VehicleUpdateDTO;
import ua.edu.viti.military.dto.response.VehicleResponseDTO;
import ua.edu.viti.military.service.VehicleService;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@Tag(name = "Vehicles", description = "API для управління транспортом")
public class VehicleController {
    private final VehicleService vehicleService;
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }
    @PostMapping
    @Operation(summary = "Створити транспорт")
    public ResponseEntity<VehicleResponseDTO> create(@Valid @RequestBody VehicleCreateDTO dto) {
        VehicleResponseDTO created = vehicleService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Отримати транспорт за ID")
    public ResponseEntity<VehicleResponseDTO> getById(@PathVariable @NonNull Long id) {
        return ResponseEntity.ok(vehicleService.getById(id));
    }
    @GetMapping
    @Operation(summary = "Отримати всі транспортні засоби")
    public ResponseEntity<List<VehicleResponseDTO>> getAll() {
        return ResponseEntity.ok(vehicleService.getAll());
    }
    @PutMapping("/{id}")
    @Operation(summary = "Оновити транспорт")
    public ResponseEntity<VehicleResponseDTO> update(@PathVariable @NonNull Long id, @Valid @RequestBody VehicleUpdateDTO dto) {
        return ResponseEntity.ok(vehicleService.update(id, dto));
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити транспорт")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {
        vehicleService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/requiring-maintenance")
    @Operation(summary = "Транспорт що потребує ТО")
    public ResponseEntity<List<VehicleResponseDTO>> getRequiringMaintenance() {
        return ResponseEntity.ok(vehicleService.findRequiringMaintenance());
    }
}
