package ua.edu.viti.warehouse.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO для створення нового водія військового транспорту")
public class DriverCreateDTO {

    @Schema(description = "Військовий ідентифікаційний номер", example = "UA12345678", required = true)
    @NotBlank(message = "Військовий ID обов'язковий")
    @Size(max = 50, message = "Військовий ID не може бути довшим за 50 символів")
    private String militaryId;

    @Schema(description = "Ім'я водія", example = "Іван", required = false)
    @Size(max = 50, message = "Ім'я не може бути довшим за 50 символів")
    private String firstName;

    @Schema(description = "Прізвище водія", example = "Іванов", required = false)
    @Size(max = 50, message = "Прізвище не може бути довшим за 50 символів")
    private String lastName;

    @Schema(description = "По-батькові", example = "Іванович", required = false)
    @Size(max = 50, message = "По-батькові не може бути довшим за 50 символів")
    private String middleName;

    @Schema(description = "Звання", example = "Старший сержант", required = false)
    @Size(max = 50, message = "Звання не може бути довшим за 50 символів")
    private String rank;

    @Schema(description = "Номер посвідчення водія", example = "АА123456", required = false)
    @Size(max = 50, message = "Номер посвідчення не може бути довшим за 50 символів")
    private String licenseNumber;

    @Schema(description = "Категорії посвідчення", example = "B,C,CE,D", required = false)
    @Size(max = 50, message = "Категорії не можуть бути довші за 50 символів")
    private String licenseCategories;

    @Schema(description = "Дата закінчення посвідчення", example = "2026-12-15", required = false)
    @Future(message = "Дата закінчення посвідчення має бути в майбутньому")
    private LocalDate licenseExpiryDate;

    @Schema(description = "Номер телефону", example = "+380501234567", required = false)
    @Size(max = 20, message = "Номер телефону не може бути довшим за 20 символів")
    private String phoneNumber;

    @Schema(description = "Статус активності", example = "true", required = false)
    private Boolean isActive = true; // За замовчуванням активний
}
