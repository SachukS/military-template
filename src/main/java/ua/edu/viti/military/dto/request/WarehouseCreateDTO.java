package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class WarehouseCreateDTO {
    @NotBlank(message = "Назва складу обов'язкова")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Код складу обов'язковий")
    @Size(max = 20)
    private String code;

    @NotBlank(message = "Адреса обов'язкова")
    @Size(max = 200)
    private String address;

    @NotNull @Positive
    private Integer capacity;

    private Boolean hasRefrigeration = false;
}
