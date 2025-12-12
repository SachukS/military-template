package ua.edu.viti.military.model.enums;

/**
 * Security clearance level enumeration.
 */
public enum SecurityClearance {
    UNCLASSIFIED("Незакритий"),
    CONFIDENTIAL("Конфіденційна інформація"),
    SECRET("Таємна інформація"),
    TOP_SECRET("Особливо таємна інформація");

    private final String ukrainianName;

    SecurityClearance(String ukrainianName) {
        this.ukrainianName = ukrainianName;
    }

    public String getUkrainianName() {
        return ukrainianName;
    }
}
