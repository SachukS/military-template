package ua.edu.viti.military.dto.response;

import java.time.LocalDateTime;

public class VehicleCategoryResponseDTO {
    private Long id;
    private String name;
    private String code;
    private String description;
    private String requiredLicense;
    private Integer maxLoadCapacity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public VehicleCategoryResponseDTO() {}

    public VehicleCategoryResponseDTO(Long id, String name, String code, String description, String requiredLicense, Integer maxLoadCapacity, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.description = description;
        this.requiredLicense = requiredLicense;
        this.maxLoadCapacity = maxLoadCapacity;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
