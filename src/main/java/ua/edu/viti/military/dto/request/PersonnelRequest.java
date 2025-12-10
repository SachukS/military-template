package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ua.edu.viti.military.entity.MedicalCategory;
import ua.edu.viti.military.entity.Rank;
import ua.edu.viti.military.entity.SecurityClearance;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonnelRequest {

    @NotBlank(message = "Військовий ID є обов'язковим")
    @Size(max = 50, message = "Військовий ID не може перевищувати 50 символів")
    private String militaryId;

    @NotBlank(message = "Ім'я є обов'язковим")
    @Size(max = 50, message = "Ім'я не може перевищувати 50 символів")
    private String firstName;

    @NotBlank(message = "Прізвище є обов'язковим")
    @Size(max = 50, message = "Прізвище не може перевищувати 50 символів")
    private String lastName;

    @Size(max = 50, message = "По батькові не може перевищувати 50 символів")
    private String middleName;

    @NotNull(message = "Звання є обов'язковим")
    private Rank rank;

    @Size(max = 100, message = "ВОС не може перевищувати 100 символів")
    private String specialization;

    private Long unitId;

    @NotNull(message = "Дата початку контракту є обов'язковою")
    private LocalDate contractStartDate;

    @NotNull(message = "Дата закінчення контракту є обов'язковою")
    private LocalDate contractEndDate;

    private SecurityClearance securityClearance;

    private MedicalCategory medicalCategory;

    @Size(max = 20, message = "Номер телефону не може перевищувати 20 символів")
    private String phoneNumber;

    @Email(message = "Невірний формат email")
    @Size(max = 100, message = "Email не може перевищувати 100 символів")
    private String email;
}
