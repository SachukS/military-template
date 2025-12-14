package ua.edu.viti.military.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ua.edu.viti.military.model.enums.MedicalCategory;
import ua.edu.viti.military.model.enums.Rank;
import ua.edu.viti.military.model.enums.SecurityClearance;

import java.time.LocalDate;

/**
 * DTO for Personnel.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonnelDto {
    private Long id;

    @NotBlank(message = "Military ID is required")
    private String militaryId;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    private String middleName;

    @NotNull(message = "Rank is required")
    private Rank rank;

    @NotBlank(message = "Specialization is required")
    private String specialization;

    @NotNull(message = "Contract start date is required")
    private LocalDate contractStartDate;

    @NotNull(message = "Contract end date is required")
    @FutureOrPresent(message = "Contract end date must be in future or today")
    private LocalDate contractEndDate;

    private SecurityClearance securityClearance;

    private MedicalCategory medicalCategory;

    private String phoneNumber;

    @Email(message = "Email should be valid")
    private String email;

    private Long militaryUnitId;

    private String militaryUnitName;
}
