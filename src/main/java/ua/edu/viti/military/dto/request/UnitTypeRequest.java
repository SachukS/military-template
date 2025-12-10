package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UnitTypeRequest {

    @NotBlank(message = "Назва типу підрозділу є обов'язковою")
    @Size(max = 100, message = "Назва не може перевищувати 100 символів")
    private String name;

    @NotBlank(message = "Код типу підрозділу є обов'язковим")
    @Size(max = 20, message = "Код не може перевищувати 20 символів")
    private String code;

    @Size(max = 500, message = "Опис не може перевищувати 500 символів")
    private String description;

    @NotNull(message = "Рівень ієрархії є обов'язковим")
    @Min(value = 1, message = "Рівень ієрархії має бути від 1 до 10")
    @Max(value = 10, message = "Рівень ієрархії має бути від 1 до 10")
    private Integer hierarchy;

    @Min(value = 1, message = "Типова чисельність має бути більше 0")
    private Integer typicalSize;
}
