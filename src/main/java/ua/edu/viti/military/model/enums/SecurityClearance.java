package ua.edu.viti.military.model.enums;

public enum SecurityClearance {
    UNCLASSIFIED,
    RESTRICTED,
    CONFIDENTIAL,
    SECRET,
    TOP_SECRET;

    public boolean meetsRequirement(SecurityClearance required) {
        if (required == null) return true;
        return this.ordinal() >= required.ordinal();
    }
}
