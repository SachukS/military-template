package ua.edu.viti.warehouse.dto.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseUpdateDTO {

    @Size(max = 100, message = "Назва не може бути довшою за 100 символів")
    private String name;

    @Size(max = 200, message = "Адреса не може бути довшою за 200 символів")
    private String address;

    @Positive(message = "Вмістимість має бути позитивною")
    private Integer capacity;

    @Positive(message = "Поточна заповненість має бути позитивною")
    private Integer currentOccupancy;

    private Boolean hasRefrigeration;
}
