package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.PersonnelCreateDTO;
import ua.edu.viti.military.dto.response.PersonnelResponseDTO;
import ua.edu.viti.military.service.PersonnelService;
import java.util.List;

@RestController
@RequestMapping("/api/personnel")
@RequiredArgsConstructor
@Tag(name = "Personnel API", description = "Управління особовим складом")
public class PersonnelController {

    private final PersonnelService service;

    @PostMapping
    @Operation(summary = "Створити запис")
    public ResponseEntity<PersonnelResponseDTO> create(@Valid @RequestBody PersonnelCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    @Operation(summary = "Отримати всіх")
    public ResponseEntity<List<PersonnelResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}