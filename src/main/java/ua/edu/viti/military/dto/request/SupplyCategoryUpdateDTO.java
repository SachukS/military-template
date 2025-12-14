package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplyCategoryUpdateDTO {

    // Тільки поля, які можна змінювати
    @Size(max = 100, message = "Назва не може бути довшою за 100 символів")
    private String name;

    @Size(max = 20, message = "Код не може бути довшим за 20 символів")
    private String code;

    @Size(max = 500, message = "Опис не може бути довшим за 500 символів")
    private String description;

    private Boolean requiresColdStorage;
}
