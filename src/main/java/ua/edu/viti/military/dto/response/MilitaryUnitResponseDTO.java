package ua.edu.viti.military.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MilitaryUnitResponseDTO {
    private Long id;
    private String name;
    private String code;
    private UnitTypeResponseDTO unitType;
    private Long parentUnitId;
    private String parentUnitName;
    private Long commanderId;
    private String commanderName;
    private String location;
    private LocalDate formationDate;
    private Integer strength;
    private Integer currentStrength;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public MilitaryUnitResponseDTO() {
    }

    public MilitaryUnitResponseDTO(Long id, String name, String code, UnitTypeResponseDTO unitType, Long parentUnitId, String parentUnitName, Long commanderId, String commanderName, String location, LocalDate formationDate, Integer strength, Integer currentStrength, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.unitType = unitType;
        this.parentUnitId = parentUnitId;
        this.parentUnitName = parentUnitName;
        this.commanderId = commanderId;
        this.commanderName = commanderName;
        this.location = location;
        this.formationDate = formationDate;
        this.strength = strength;
        this.currentStrength = currentStrength;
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

    public UnitTypeResponseDTO getUnitType() {
        return unitType;
    }

    public void setUnitType(UnitTypeResponseDTO unitType) {
        this.unitType = unitType;
    }

    public Long getParentUnitId() {
        return parentUnitId;
    }

    public void setParentUnitId(Long parentUnitId) {
        this.parentUnitId = parentUnitId;
    }

    public String getParentUnitName() {
        return parentUnitName;
    }

    public void setParentUnitName(String parentUnitName) {
        this.parentUnitName = parentUnitName;
    }

    public Long getCommanderId() {
        return commanderId;
    }

    public void setCommanderId(Long commanderId) {
        this.commanderId = commanderId;
    }

    public String getCommanderName() {
        return commanderName;
    }

    public void setCommanderName(String commanderName) {
        this.commanderName = commanderName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getFormationDate() {
        return formationDate;
    }

    public void setFormationDate(LocalDate formationDate) {
        this.formationDate = formationDate;
    }

    public Integer getStrength() {
        return strength;
    }

    public void setStrength(Integer strength) {
        this.strength = strength;
    }

    public Integer getCurrentStrength() {
        return currentStrength;
    }

    public void setCurrentStrength(Integer currentStrength) {
        this.currentStrength = currentStrength;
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
        return "MilitaryUnitResponseDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", unitType=" + unitType +
                ", parentUnitId=" + parentUnitId +
                ", parentUnitName='" + parentUnitName + '\'' +
                ", commanderId=" + commanderId +
                ", commanderName='" + commanderName + '\'' +
                ", location='" + location + '\'' +
                ", formationDate=" + formationDate +
                ", strength=" + strength +
                ", currentStrength=" + currentStrength +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
