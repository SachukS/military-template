package ua.edu.viti.military.dto.response;

import java.time.LocalDateTime;

public class UnitTypeResponseDTO {
    private Long id;
    private String name;
    private String code;
    private String description;
    private Integer hierarchy;
    private Integer typicalSize;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UnitTypeResponseDTO() {
    }

    public UnitTypeResponseDTO(Long id, String name, String code, String description, Integer hierarchy, Integer typicalSize, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.description = description;
        this.hierarchy = hierarchy;
        this.typicalSize = typicalSize;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getHierarchy() {
        return hierarchy;
    }

    public void setHierarchy(Integer hierarchy) {
        this.hierarchy = hierarchy;
    }

    public Integer getTypicalSize() {
        return typicalSize;
    }

    public void setTypicalSize(Integer typicalSize) {
        this.typicalSize = typicalSize;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "UnitTypeResponseDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", description='" + description + '\'' +
                ", hierarchy=" + hierarchy +
                ", typicalSize=" + typicalSize +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
