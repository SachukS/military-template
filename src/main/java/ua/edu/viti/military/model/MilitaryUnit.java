package ua.edu.viti.military.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

import ua.edu.viti.military.model.enums.UnitType;

@Entity
@Table(name = "military_unit")
public class MilitaryUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private UnitType unitType;

    @OneToMany(mappedBy = "militaryUnit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Assignment> assignments = new ArrayList<>();

    public MilitaryUnit() {
    }

    public MilitaryUnit(String name, UnitType unitType) {
        this.name = name;
        this.unitType = unitType;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UnitType getUnitType() {
        return unitType;
    }

    public void setUnitType(UnitType unitType) {
        this.unitType = unitType;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public void addAssignment(Assignment a) {
        assignments.add(a);
        a.setMilitaryUnit(this);
    }

    public void removeAssignment(Assignment a) {
        assignments.remove(a);
        a.setMilitaryUnit(null);
    }
}
