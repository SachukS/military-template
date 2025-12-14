package ua.edu.viti.military.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for MilitaryUnit.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MilitaryUnitDto {
    private Long id;

    @NotBlank(message = "Unit name is required")
    private String name;

    @NotBlank(message = "Unit code is required")
    private String code;

    @NotNull(message = "Unit type ID is required")
    private Long unitTypeId;

    private String unitTypeName;

    private String location;

    @NotNull(message = "Unit strength is required")
    @Positive(message = "Unit strength must be positive")
    private Integer strength;

    @Positive(message = "Current strength must be non-negative")
    private Integer currentStrength;
}
