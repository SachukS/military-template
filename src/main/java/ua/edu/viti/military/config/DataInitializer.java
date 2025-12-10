package ua.edu.viti.military.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ua.edu.viti.military.model.MilitaryUnit;
import ua.edu.viti.military.model.Personnel;
import ua.edu.viti.military.model.enums.MedicalCategory;
import ua.edu.viti.military.model.enums.Rank;
import ua.edu.viti.military.model.enums.SecurityClearance;
import ua.edu.viti.military.model.enums.Specialization;
import ua.edu.viti.military.model.enums.UnitType;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner init(PersonnelRepository personnelRepository, MilitaryUnitRepository unitRepository) {
        return args -> {
            if (personnelRepository.count() == 0) {
                Personnel p = new Personnel(
                        "UA12345678",
                        "Іваненко",
                        "О.П.",
                        Rank.LIEUTENANT,
                        Specialization.COMMANDER_OF_PLATOON,
                        LocalDate.of(2026, 3, 15),
                        SecurityClearance.SECRET,
                        MedicalCategory.A1
                );
                personnelRepository.save(p);
            }

            if (unitRepository.count() == 0) {
                MilitaryUnit u = new MilitaryUnit("1-а механізована рота", UnitType.COMPANY);
                unitRepository.save(u);
            }
        };
    }
}
