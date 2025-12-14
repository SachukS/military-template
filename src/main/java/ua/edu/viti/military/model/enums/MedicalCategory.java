package ua.edu.viti.military.model.enums;

/**
 * Medical fitness category enumeration.
 */
public enum MedicalCategory {
    A1("A1 - Повністю придатен"),
    A2("A2 - Придатен"),
    A3("A3 - Придатен з обмеженнями"),
    B1("B1 - Придатен з рекомендаціями"),
    B2("B2 - Непридатен тимчасово"),
    C("C - Непридатен");

    private final String description;

    MedicalCategory(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
