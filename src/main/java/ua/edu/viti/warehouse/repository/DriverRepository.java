package ua.edu.viti.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.edu.viti.warehouse.entity.Driver;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

    Optional<Driver> findByMilitaryId(String militaryId);

    boolean existsByMilitaryId(String militaryId);

    Optional<Driver> findByLicenseNumber(String licenseNumber);

    boolean existsByLicenseNumber(String licenseNumber);

    List<Driver> findByIsActive(Boolean isActive);

    List<Driver> findByLicenseExpiryDateBefore(LocalDate date);

    List<Driver> findByLastNameContainingIgnoreCase(String lastName);

    List<Driver> findByIsActiveAndLicenseExpiryDateAfter(Boolean isActive, LocalDate date);
}
