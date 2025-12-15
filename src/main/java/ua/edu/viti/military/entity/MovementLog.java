package ua.edu.viti.military.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "movement_log")
@EntityListeners(AuditingEntityListener.class)
public class MovementLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entity_type", length = 50)
    private String entityType;

    @Column(name = "entity_id")
    private Long entityId;

    @Enumerated(EnumType.STRING)
    @Column(name = "operation_type", length = 50)
    private MovementType operationType;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "notes", length = 1000)
    private String notes;

    @Column(name = "performed_by", length = 100)
    private String performedBy;

    @CreatedDate
    @Column(name = "performed_at", nullable = false, updatable = false)
    private LocalDateTime performedAt;

    @Version
    private Long version;

    public MovementLog() {}

    public MovementLog(Long id, String entityType, Long entityId, MovementType operationType, Integer quantity, String notes, String performedBy, LocalDateTime performedAt, Long version) {
        this.id = id;
        this.entityType = entityType;
        this.entityId = entityId;
        this.operationType = operationType;
        this.quantity = quantity;
        this.notes = notes;
        this.performedBy = performedBy;
        this.performedAt = performedAt;
        this.version = version;
    }

    public Long getId() {
        return id;
    }

    public String getEntityType() {
        return entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public MovementType getOperationType() {
        return operationType;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getNotes() {
        return notes;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public Long getVersion() {
        return version;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public void setOperationType(MovementType operationType) {
        this.operationType = operationType;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public void setPerformedAt(LocalDateTime performedAt) {
        this.performedAt = performedAt;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}
