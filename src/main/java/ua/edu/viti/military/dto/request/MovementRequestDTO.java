package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovementRequestDTO {
    @NotNull
    private Long entityId;

    @NotBlank
    private String entityType; // e.g., PERSONNEL, EQUIPMENT

    @NotBlank
    private String operation; // e.g., ASSIGN, TRANSFER, DISMISS

    private String changes; // JSON or textual description
}
