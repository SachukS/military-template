package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SupplyCategoryUpdateDTO {
    @Size(max = 100)
    private String name;

    @Size(max = 20)
    private String code;

    @Size(max = 500)
    private String description;

    private Boolean requiresColdStorage;
}
