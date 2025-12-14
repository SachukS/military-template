package ua.edu.viti.military.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for UnitType.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UnitTypeDto {
    private Long id;

    @NotBlank(message = "Unit type name is required")
    private String name;

    @NotBlank(message = "Unit type code is required")
    private String code;

    private String description;

    @NotNull(message = "Hierarchy level is required")
    @Positive(message = "Hierarchy must be positive")
    private Integer hierarchy;

    @NotNull(message = "Typical size is required")
    @Positive(message = "Typical size must be positive")
    private Integer typicalSize;
}
