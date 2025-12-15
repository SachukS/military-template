package ua.edu.viti.military.event;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.context.ApplicationEvent;
import ua.edu.viti.military.entity.Personnel;

@Data
@EqualsAndHashCode(callSuper = false)
public class PersonnelMovementEvent extends ApplicationEvent {
    private Personnel personnel;
    private String operationType;  // APPOINTED, TRANSFERRED, DISCHARGED
    private String description;
    private String performedBy;

    public PersonnelMovementEvent(Object source, Personnel personnel, String operationType, String description, String performedBy) {
        super(source);
        this.personnel = personnel;
        this.operationType = operationType;
        this.description = description;
        this.performedBy = performedBy;
    }
}
