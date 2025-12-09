package ua.edu.viti.warehouse.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ItemCreateRequest {
    @NotBlank(message = "SKU is required")
    @Pattern(regexp = "^[A-Z0-9_-]{3,20}$", message = "SKU format invalid")
    private String sku;

    @NotBlank(message = "Name is required")
    private String name;

    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer quantity = 0;

    private String location;
}
