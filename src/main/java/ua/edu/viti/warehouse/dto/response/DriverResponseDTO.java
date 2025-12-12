package ua.edu.viti.warehouse.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Інформація про водія військового транспорту")
public class DriverResponseDTO {

    @Schema(description = "Унікальний ідентифікатор водія", example = "1")
    private Long id;

    @Schema(description = "Військовий ідентифікаційний номер", example = "UA12345678")
    private String militaryId;

    @Schema(description = "Ім'я водія", example = "Іван")
    private String firstName;

    @Schema(description = "Прізвище водія", example = "Іванов")
    private String lastName;

    @Schema(description = "По-батькові", example = "Іванович")
    private String middleName;

    @Schema(description = "Звання", example = "Старший сержант")
    private String rank;

    @Schema(description = "Номер посвідчення водія", example = "АА123456")
    private String licenseNumber;

    @Schema(description = "Категорії водійського посвідчення", example = "B,C,CE,D")
    private String licenseCategories;

    @Schema(description = "Дата закінчення посвідчення", example = "2026-12-15")
    private LocalDate licenseExpiryDate;

    @Schema(description = "Номер телефону", example = "+380501234567")
    private String phoneNumber;

    @Schema(description = "Статус активності", example = "true")
    private Boolean isActive;

    @Schema(description = "Дата створення запису", example = "2024-12-01T14:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Дата останнього оновлення запису", example = "2024-12-01T14:30:00")
    private LocalDateTime updatedAt;

    public String getFullName() {
        return String.format("%s %s %s", lastName, firstName, middleName)
                .trim().replaceAll(" +", " ");
    }

    public Boolean isLicenseValid() {
        if (licenseExpiryDate == null) {
            return false;
        }
        return licenseExpiryDate.isAfter(LocalDate.now());
    }

    public Boolean canDrive() {
        return isActive != null && isActive && isLicenseValid();
    }
}
