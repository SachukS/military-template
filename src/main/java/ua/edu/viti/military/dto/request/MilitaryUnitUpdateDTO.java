package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class MilitaryUnitUpdateDTO {

    @Size(max = 150, message = "Назва не може бути довшою за 150 символів")
    private String name;

    private Long parentUnitId;

    private Long commanderId;

    @Size(max = 200, message = "Локація не може бути довшою за 200 символів")
    private String location;

    private LocalDate formationDate;

    @Positive(message = "Штатна чисельність має бути позитивним числом")
    private Integer strength;

    @Positive(message = "Поточна чисельність має бути позитивним числом")
    private Integer currentStrength;

    public MilitaryUnitUpdateDTO() {
    }

    public MilitaryUnitUpdateDTO(String name, Long parentUnitId, Long commanderId, String location, LocalDate formationDate, Integer strength, Integer currentStrength) {
        this.name = name;
        this.parentUnitId = parentUnitId;
        this.commanderId = commanderId;
        this.location = location;
        this.formationDate = formationDate;
        this.strength = strength;
        this.currentStrength = currentStrength;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getParentUnitId() {
        return parentUnitId;
    }

    public void setParentUnitId(Long parentUnitId) {
        this.parentUnitId = parentUnitId;
    }

    public Long getCommanderId() {
        return commanderId;
    }

    public void setCommanderId(Long commanderId) {
        this.commanderId = commanderId;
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

    @Override
    public String toString() {
        return "MilitaryUnitUpdateDTO{" +
                "name='" + name + '\'' +
                ", parentUnitId=" + parentUnitId +
                ", commanderId=" + commanderId +
                ", location='" + location + '\'' +
                ", formationDate=" + formationDate +
                ", strength=" + strength +
                ", currentStrength=" + currentStrength +
                '}';
    }
}
