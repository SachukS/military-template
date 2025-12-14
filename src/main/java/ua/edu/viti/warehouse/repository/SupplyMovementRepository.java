package ua.edu.viti.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ua.edu.viti.warehouse.entity.MovementType;
import ua.edu.viti.warehouse.entity.SupplyMovement;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SupplyMovementRepository extends JpaRepository<SupplyMovement, Long> {

    // Історія операцій для конкретного item
    List<SupplyMovement> findByItemIdOrderByPerformedAtDesc(Long itemId);

    // Операції певного типу
    List<SupplyMovement> findByType(MovementType type);

    // Операції за період
    List<SupplyMovement> findByPerformedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    // Статистика: сумарна кількість виданого за період
    @Query("SELECT SUM(m.quantity) FROM SupplyMovement m " +
            "WHERE m.type = :type AND m.performedAt BETWEEN :start AND :end")
    Integer calculateTotalQuantity(
            MovementType type,
            LocalDateTime start,
            LocalDateTime end
    );
}