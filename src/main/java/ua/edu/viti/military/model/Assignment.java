package ua.edu.viti.military.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

import ua.edu.viti.military.model.enums.SecurityClearance;
import ua.edu.viti.military.model.enums.Specialization;

@Entity
@Table(name = "assignment")
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personnel_id")
    private Personnel personnel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id")
    private MilitaryUnit militaryUnit;

    @NotBlank
    private String positionName;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Specialization requiredSpecialization;

    @Enumerated(EnumType.STRING)
    private SecurityClearance requiredClearance;

    @NotNull
    private LocalDate startDate;

    private LocalDate endDate;

    private boolean active = true;

    public Assignment() {
    }

    public Long getId() {
        return id;
    }

    public Personnel getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Personnel personnel) {
        this.personnel = personnel;
    }

    public MilitaryUnit getMilitaryUnit() {
        return militaryUnit;
    }

    public void setMilitaryUnit(MilitaryUnit militaryUnit) {
        this.militaryUnit = militaryUnit;
    }

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    public Specialization getRequiredSpecialization() {
        return requiredSpecialization;
    }

    public void setRequiredSpecialization(Specialization requiredSpecialization) {
        this.requiredSpecialization = requiredSpecialization;
    }

    public SecurityClearance getRequiredClearance() {
        return requiredClearance;
    }

    public void setRequiredClearance(SecurityClearance requiredClearance) {
        this.requiredClearance = requiredClearance;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
