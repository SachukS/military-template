package ua.edu.viti.military.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.ApplicationEvent;
import ua.edu.viti.military.model.entity.Personnel;
import ua.edu.viti.military.model.entity.MilitaryUnit;

import java.time.LocalDateTime;

/**
 * Event, що публікується при переміщенні персоналу
 */
@Data
public class PersonnelMovedEvent extends ApplicationEvent {
    
    private Personnel personnel;
    private MilitaryUnit fromUnit;
    private MilitaryUnit toUnit;
    private LocalDateTime movedAt;
    private String performedBy;
    
    public PersonnelMovedEvent(Object source, Personnel personnel, MilitaryUnit fromUnit, 
                              MilitaryUnit toUnit, String performedBy) {
        super(source);
        this.personnel = personnel;
        this.fromUnit = fromUnit;
        this.toUnit = toUnit;
        this.movedAt = LocalDateTime.now();
        this.performedBy = performedBy;
    }
}
