package ua.edu.viti.military.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MovementResponseDTO {
    private Long id;
    private Long entityId;
    private String entityType;
    private String operation;
    private String changes;
    private String performedBy;
    private LocalDateTime performedAt;
}
