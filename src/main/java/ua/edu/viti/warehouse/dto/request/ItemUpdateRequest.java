package ua.edu.viti.warehouse.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ItemUpdateRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer quantity;

    private String location;
}
