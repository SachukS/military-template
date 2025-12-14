package ua.edu.viti.military.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;
@Data
public class SupplyCategoryCreateDTO {
    @NotBlank @Size(max = 100) private String name;
    @NotBlank @Size(max = 20) private String code;
    @Size(max = 500) private String description;
    private Boolean requiresColdStorage = false;
}
