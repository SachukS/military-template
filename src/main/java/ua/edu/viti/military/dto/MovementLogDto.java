package ua.edu.viti.military.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO для переміщення персоналу
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovementLogDto {

    private Long id;

    private Long personnelId;
    private String personnelName;

    private Long fromUnitId;
    private String fromUnitName;

    private Long toUnitId;
    private String toUnitName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime movementDate;

    private String movementType;
    private String reason;
    private String createdBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
