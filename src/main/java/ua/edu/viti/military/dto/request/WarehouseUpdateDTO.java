package ua.edu.viti.military.dto.request;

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

    @Size(max = 20, message = "Код не може бути довшим за 20 символів")
    private String code;

    @Size(max = 200, message = "Адреса не може бути довшою за 200 символів")
    private String address;

    @Positive(message = "Ємність має бути додатнім числом")
    private Integer capacity;

    private Boolean hasRefrigeration;
}
