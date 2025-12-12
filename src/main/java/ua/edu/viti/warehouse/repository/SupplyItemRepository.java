package ua.edu.viti.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.edu.viti.warehouse.entity.HazardClass;
import ua.edu.viti.warehouse.entity.ItemStatus;
import ua.edu.viti.warehouse.entity.SupplyItem;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SupplyItemRepository extends JpaRepository<SupplyItem, Long> {

    Optional<SupplyItem> findByBatchNumber(String batchNumber);

    boolean existsByBatchNumber(String batchNumber);

    List<SupplyItem> findByCategoryId(Long categoryId);

    List<SupplyItem> findByStatus(ItemStatus status);

    long countByStatus(ItemStatus status);

    List<SupplyItem> findByExpirationDateBefore(LocalDate date);

    List<SupplyItem> findByWarehouseId(Long warehouseId);

    List<SupplyItem> findByHazardClass(HazardClass hazardClass);

    List<SupplyItem> findByQuantityLessThan(Integer threshold);

    @Query("SELECT i FROM SupplyItem i WHERE i.status = :status AND i.category.id = :categoryId")
    List<SupplyItem> findByStatusAndCategoryId(@Param("status") ItemStatus status, @Param("categoryId") Long categoryId);
}
