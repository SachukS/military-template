package ua.edu.viti.military.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.MovementRequestDTO;
import ua.edu.viti.military.dto.response.MovementResponseDTO;
import ua.edu.viti.military.service.MovementService;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
@Slf4j
public class MovementController {

    private final MovementService movementService;

    @PostMapping
    public ResponseEntity<MovementResponseDTO> create(@Valid @RequestBody MovementRequestDTO dto,
                                                      @RequestHeader(value = "X-User", required = false) String user) {
        MovementResponseDTO resp = movementService.logOperation(dto, user);
        return ResponseEntity.status(201).body(resp);
    }

    @GetMapping("/history")
    public ResponseEntity<List<MovementResponseDTO>> history(@RequestParam String entityType,
                                                              @RequestParam Long entityId) {
        return ResponseEntity.ok(movementService.getHistory(entityType, entityId));
    }
}
