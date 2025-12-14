package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class WarehouseUpdateDTO {
    @Size(max = 100)
    private String name;

    @Size(max = 20)
    private String code;

    @Size(max = 200)
    private String address;

    @Positive
    private Integer capacity;

    private Boolean hasRefrigeration;
}
