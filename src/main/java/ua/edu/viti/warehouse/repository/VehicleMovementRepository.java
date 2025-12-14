package ua.edu.viti.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.edu.viti.warehouse.entity.VehicleMovement;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VehicleMovementRepository extends JpaRepository<VehicleMovement, Long> {
    List<VehicleMovement> findByVehicleId(Long vehicleId);

    List<VehicleMovement> findByDriverId(Long driverId);

    @Query("SELECT vm FROM VehicleMovement vm WHERE vm.vehicle.id = :vehicleId ORDER BY vm.performedAt DESC")
    List<VehicleMovement> findRecentMovementsForVehicle(@Param("vehicleId") Long vehicleId);

    @Query("SELECT vm FROM VehicleMovement vm WHERE vm.performedAt BETWEEN :startDate AND :endDate")
    List<VehicleMovement> findMovementsByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    List<VehicleMovement> findByStatus(String status);
}
