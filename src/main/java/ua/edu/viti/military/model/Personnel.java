package ua.edu.viti.military.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ua.edu.viti.military.model.enums.MedicalCategory;
import ua.edu.viti.military.model.enums.Rank;
import ua.edu.viti.military.model.enums.SecurityClearance;
import ua.edu.viti.military.model.enums.Specialization;

@Entity
@Table(name = "personnel", uniqueConstraints = {@UniqueConstraint(columnNames = {"military_id"})})
public class Personnel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "military_id", nullable = false, unique = true)
    @NotBlank
    private String militaryId;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Rank rank;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Specialization specialization;

    @NotNull
    private LocalDate contractEndDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SecurityClearance securityClearance;

    @NotNull
    @Enumerated(EnumType.STRING)
    private MedicalCategory medicalCategory;

    @OneToMany(mappedBy = "personnel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Assignment> assignments = new ArrayList<>();

    public Personnel() {
    }

    public Personnel(String militaryId, String firstName, String lastName, Rank rank, Specialization specialization, LocalDate contractEndDate, SecurityClearance securityClearance, MedicalCategory medicalCategory) {
        this.militaryId = militaryId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.rank = rank;
        this.specialization = specialization;
        this.contractEndDate = contractEndDate;
        this.securityClearance = securityClearance;
        this.medicalCategory = medicalCategory;
    }

    public Long getId() {
        return id;
    }

    public String getMilitaryId() {
        return militaryId;
    }

    public void setMilitaryId(String militaryId) {
        this.militaryId = militaryId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Rank getRank() {
        return rank;
    }

    public void setRank(Rank rank) {
        this.rank = rank;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }

    public LocalDate getContractEndDate() {
        return contractEndDate;
    }

    public void setContractEndDate(LocalDate contractEndDate) {
        this.contractEndDate = contractEndDate;
    }

    public SecurityClearance getSecurityClearance() {
        return securityClearance;
    }

    public void setSecurityClearance(SecurityClearance securityClearance) {
        this.securityClearance = securityClearance;
    }

    public MedicalCategory getMedicalCategory() {
        return medicalCategory;
    }

    public void setMedicalCategory(MedicalCategory medicalCategory) {
        this.medicalCategory = medicalCategory;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public void addAssignment(Assignment a) {
        assignments.add(a);
        a.setPersonnel(this);
    }

    public void removeAssignment(Assignment a) {
        assignments.remove(a);
        a.setPersonnel(null);
    }
}
