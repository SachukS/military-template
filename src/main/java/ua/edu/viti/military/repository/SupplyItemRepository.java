package ua.edu.viti.military.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.edu.viti.military.entity.HazardClass;
import ua.edu.viti.military.entity.ItemStatus;
import ua.edu.viti.military.entity.SupplyItems;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public  interface  SupplyItemRepository extends JpaRepository<SupplyItems, Long> {

    // 1. Пошук по унікальному ідентифікатору (batchNumber)
    Optional<SupplyItems> findByBatchNumber(String batchNumber);

    // 2. Перевірка існування
    boolean existsByBatchNumber(String batchNumber);

    // 3. Пошук по категорії
    List<SupplyItems> findByCategoryId(Long categoryId);

    // 4. Пошук по статусу
    List<SupplyItems> findByStatus(ItemStatus status);

    // 5. Підрахунок по статусу
    long countByStatus(ItemStatus status);

    // Додаткові методи для Варіанту A

    // Знайти матеріали з терміном придатності раніше заданої дати
    List<SupplyItems> findByExpirationDateBefore(LocalDate date);

    // Знайти по складу
    List<SupplyItems> findByWarehouseId(Long warehouseId);

    // Знайти по класу небезпеки
    List<SupplyItems> findByHazardClass(HazardClass hazardClass);

    // Знайти з кількістю менше ніж X (для сповіщень про низькі залишки)
    List<SupplyItems> findByQuantityLessThan(Integer threshold);

    List<SupplyItems> findByStatusAndCategoryId(ItemStatus status, Long categoryId);

    // JPQL JOIN FETCH приклад, щоб уникнути проблеми N+1
    @Query("SELECT i FROM SupplyItems i JOIN FETCH i.category WHERE i.status = :status")
    List<SupplyItems> findByStatusWithCategory(@Param("status") ItemStatus status);

}