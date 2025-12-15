package ua.edu.viti.military.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PersonnelResponseDTO {
    private Long id;
    private String fullName;
    private String rank;
    private LocalDate contractEndDate;
}