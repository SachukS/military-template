package ua.edu.viti.military.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilitaryUnitResponse {

    private Long id;
    private String name;
    private String code;
    private UnitTypeResponse unitType;
    private MilitaryUnitSummary parentUnit;
    private PersonnelSummary commander;
    private String location;
    private LocalDate formationDate;
    private Integer strength;
    private Integer currentStrength;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MilitaryUnitSummary {
        private Long id;
        private String name;
        private String code;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PersonnelSummary {
        private Long id;
        private String militaryId;
        private String fullName;
        private String rank;
    }
}
