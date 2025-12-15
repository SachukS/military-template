package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import ua.edu.viti.military.entity.MovementType;

public class MovementRequestDTO {

    @NotNull
    private String entityType; // e.g., PERSONNEL, UNIT

    @NotNull
    @Positive
    private Long entityId;

    @NotNull
    private MovementType type;

    @Positive
    private Integer quantity;

    private String notes;

    public MovementRequestDTO() {}

    public MovementRequestDTO(String entityType, Long entityId, MovementType type, Integer quantity, String notes) {
        this.entityType = entityType;
        this.entityId = entityId;
        this.type = type;
        this.quantity = quantity;
        this.notes = notes;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public MovementType getType() {
        return type;
    }

    public void setType(MovementType type) {
        this.type = type;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
