package ua.edu.viti.military.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ua.edu.viti.military.dto.request.MovementRequestDTO;
import ua.edu.viti.military.dto.response.MovementResponseDTO;
import ua.edu.viti.military.service.MovementService;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
@Slf4j
public class MovementController {

    private final MovementService movementService;

    public MovementController(MovementService movementService) {
        this.movementService = movementService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    public ResponseEntity<MovementResponseDTO> record(@Valid @RequestBody MovementRequestDTO dto,
                                                       @RequestHeader(value = "X-User", required = false) String user) {
        MovementResponseDTO res = movementService.recordMovement(dto, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping("/history/{entityType}/{entityId}")
    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR','VIEWER')")
    public ResponseEntity<List<MovementResponseDTO>> history(@PathVariable String entityType, @PathVariable Long entityId) {
        List<MovementResponseDTO> list = movementService.getHistory(entityType, entityId);
        return ResponseEntity.ok(list);
    }
}
