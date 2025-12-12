package ua.edu.viti.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ua.edu.viti.warehouse.entity.FuelType;
import ua.edu.viti.warehouse.entity.Vehicle;
import ua.edu.viti.warehouse.entity.VehicleStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    Optional<Vehicle> findByRegistrationNumber(String registrationNumber);

    boolean existsByRegistrationNumber(String registrationNumber);

    List<Vehicle> findByDriverId(Long driverId);

    List<Vehicle> findByFuelType(FuelType fuelType);

    List<Vehicle> findByCategoryId(Long categoryId);

    List<Vehicle> findByStatus(VehicleStatus status);

    List<Vehicle> findByMileageBetween(Integer minMileage, Integer maxMileage);

    @Query("SELECT v FROM Vehicle v WHERE " +
            "v.lastMaintenanceMileage IS NOT NULL AND " +
            "(v.mileage - v.lastMaintenanceMileage) >= v.maintenanceIntervalKm")
    List<Vehicle> findVehiclesRequiringMaintenance();

    Optional<Vehicle> findByEngineNumber(String engineNumber);

    Optional<Vehicle> findByChassisNumber(String chassisNumber);

    long countByStatus(VehicleStatus status);
}
