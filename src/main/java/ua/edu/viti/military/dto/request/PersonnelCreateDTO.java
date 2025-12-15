package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ua.edu.viti.military.entity.MedicalCategory;
import ua.edu.viti.military.entity.Rank;
import ua.edu.viti.military.entity.SecurityClearance;

import java.time.LocalDate;

public class PersonnelCreateDTO {

    @NotBlank(message = "Військовий ID обов'язковий")
    @Size(max = 50, message = "Військовий ID не може бути довшим за 50 символів")
    private String militaryId;

    @NotBlank(message = "Ім'я обов'язкове")
    @Size(max = 50, message = "Ім'я не може бути довшим за 50 символів")
    private String firstName;

    @NotBlank(message = "Прізвище обов'язкове")
    @Size(max = 50, message = "Прізвище не може бути довшим за 50 символів")
    private String lastName;

    @Size(max = 50, message = "По батькові не може бути довшим за 50 символів")
    private String middleName;

    @NotNull(message = "Звання обов'язкове")
    private Rank rank;

    @Size(max = 100, message = "Спеціалізація не може бути довшою за 100 символів")
    private String specialization;

    private Long unitId;

    @NotNull(message = "Дата початку контракту обов'язкова")
    private LocalDate contractStartDate;

    @NotNull(message = "Дата закінчення контракту обов'язкова")
    private LocalDate contractEndDate;

    private SecurityClearance securityClearance;

    private MedicalCategory medicalCategory;

    @Size(max = 20, message = "Номер телефону не може бути довшим за 20 символів")
    private String phoneNumber;

    @Email(message = "Невірний формат email")
    @Size(max = 100, message = "Email не може бути довшим за 100 символів")
    private String email;

    public PersonnelCreateDTO() {
    }

    public PersonnelCreateDTO(String militaryId, String firstName, String lastName, String middleName, Rank rank, String specialization, Long unitId, LocalDate contractStartDate, LocalDate contractEndDate, SecurityClearance securityClearance, MedicalCategory medicalCategory, String phoneNumber, String email) {
        this.militaryId = militaryId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.rank = rank;
        this.specialization = specialization;
        this.unitId = unitId;
        this.contractStartDate = contractStartDate;
        this.contractEndDate = contractEndDate;
        this.securityClearance = securityClearance;
        this.medicalCategory = medicalCategory;
        this.phoneNumber = phoneNumber;
        this.email = email;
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

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public Rank getRank() {
        return rank;
    }

    public void setRank(Rank rank) {
        this.rank = rank;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Long getUnitId() {
        return unitId;
    }

    public void setUnitId(Long unitId) {
        this.unitId = unitId;
    }

    public LocalDate getContractStartDate() {
        return contractStartDate;
    }

    public void setContractStartDate(LocalDate contractStartDate) {
        this.contractStartDate = contractStartDate;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "PersonnelCreateDTO{" +
                "militaryId='" + militaryId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", middleName='" + middleName + '\'' +
                ", rank=" + rank +
                ", specialization='" + specialization + '\'' +
                ", unitId=" + unitId +
                ", contractStartDate=" + contractStartDate +
                ", contractEndDate=" + contractEndDate +
                ", securityClearance=" + securityClearance +
                ", medicalCategory=" + medicalCategory +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
