package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;

public class VehicleCategoryCreateDTO {
    @NotBlank(message = "Назва категорії обов'язкова")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Код категорії обов'язковий")
    @Size(max = 20)
    private String code;

    @Size(max = 500)
    private String description;

    @Size(max = 20)
    private String requiredLicense;

    @Positive(message = "Максимальна вантажопідйомність має бути позитивною")
    private Integer maxLoadCapacity;

    public VehicleCategoryCreateDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getRequiredLicense() { return requiredLicense; }
    public void setRequiredLicense(String requiredLicense) { this.requiredLicense = requiredLicense; }
    public Integer getMaxLoadCapacity() { return maxLoadCapacity; }
    public void setMaxLoadCapacity(Integer maxLoadCapacity) { this.maxLoadCapacity = maxLoadCapacity; }
}
