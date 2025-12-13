package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.model.entity.MovementLog;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository для управління логуванням переміщень персоналу
 */
@Repository
public interface MovementLogRepository extends JpaRepository<MovementLog, Long> {

    /**
     * Знайти всі переміщення для конкретного військовослужбовця
     * @param personnelId ID персоналу
     * @return Список переміщень
     */
    List<MovementLog> findByPersonnelId(Long personnelId);

    /**
     * Знайти всі переміщення з певного підрозділу
     * @param fromUnitId ID підрозділу
     * @return Список переміщень
     */
    List<MovementLog> findByFromUnitId(Long fromUnitId);

    /**
     * Знайти всі переміщення в певний підрозділ
     * @param toUnitId ID підрозділу
     * @return Список переміщень
     */
    List<MovementLog> findByToUnitId(Long toUnitId);

    /**
     * Знайти переміщення за типом
     * @param movementType Тип переміщення
     * @return Список переміщень
     */
    List<MovementLog> findByMovementType(MovementLog.MovementType movementType);

    /**
     * Знайти переміщення в діапазоні дат
     * @param startDate Дата початку
     * @param endDate Дата закінчення
     * @return Список переміщень
     */
    @Query("SELECT ml FROM MovementLog ml WHERE ml.movementDate >= :startDate AND ml.movementDate <= :endDate")
    List<MovementLog> findMovementsBetweenDates(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );

    /**
     * Знайти переміщення персоналу в діапазоні дат
     * @param personnelId ID персоналу
     * @param startDate Дата початку
     * @param endDate Дата закінчення
     * @return Список переміщень
     */
    @Query("SELECT ml FROM MovementLog ml WHERE ml.personnel.id = :personnelId AND ml.movementDate >= :startDate AND ml.movementDate <= :endDate")
    List<MovementLog> findPersonnelMovementsBetweenDates(
        @Param("personnelId") Long personnelId,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );

    /**
     * Знайти останнє переміщення персоналу
     * @param personnelId ID персоналу
     * @return Останнє переміщення
     */
    @Query(value = "SELECT * FROM movement_log WHERE personnel_id = :personnelId ORDER BY movement_date DESC LIMIT 1", nativeQuery = true)
    MovementLog findLastMovementForPersonnel(@Param("personnelId") Long personnelId);

    /**
     * Кількість переміщень персоналу
     * @param personnelId ID персоналу
     * @return Кількість переміщень
     */
    long countByPersonnelId(Long personnelId);
}
