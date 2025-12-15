package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MilitaryUnitRequest {

    @NotBlank(message = "Назва підрозділу є обов'язковою")
    @Size(max = 150, message = "Назва не може перевищувати 150 символів")
    private String name;

    @NotBlank(message = "Код підрозділу є обов'язковим")
    @Size(max = 50, message = "Код не може перевищувати 50 символів")
    private String code;

    @NotNull(message = "Тип підрозділу є обов'язковим")
    private Long unitTypeId;

    private Long parentUnitId;

    private Long commanderId;

    @Size(max = 200, message = "Локація не може перевищувати 200 символів")
    private String location;

    private LocalDate formationDate;

    @Min(value = 1, message = "Штатна чисельність має бути більше 0")
    private Integer strength;

    @Min(value = 0, message = "Поточна чисельність не може бути від'ємною")
    private Integer currentStrength;
}
