package ua.edu.viti.military.dto.response;

import ua.edu.viti.military.entity.MovementType;

import java.time.LocalDateTime;

public class MovementResponseDTO {
    private Long id;
    private String entityType;
    private Long entityId;
    private MovementType type;
    private Integer quantity;
    private String notes;
    private String performedBy;
    private LocalDateTime performedAt;

    public MovementResponseDTO() {}

    public MovementResponseDTO(Long id, String entityType, Long entityId, MovementType type, Integer quantity, String notes, String performedBy, LocalDateTime performedAt) {
        this.id = id;
        this.entityType = entityType;
        this.entityId = entityId;
        this.type = type;
        this.quantity = quantity;
        this.notes = notes;
        this.performedBy = performedBy;
        this.performedAt = performedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(LocalDateTime performedAt) {
        this.performedAt = performedAt;
    }
}
