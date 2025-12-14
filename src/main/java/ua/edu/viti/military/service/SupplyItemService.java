package ua.edu.viti.military.service;

import ch.qos.logback.classic.Logger;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.military.dto.request.SupplyItemUpdateDTO;
import ua.edu.viti.military.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.military.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.military.entity.*;
import ua.edu.viti.military.exception.DuplicateResourceException;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.mapper.SupplyItemMapper;
import ua.edu.viti.military.repository.SupplyCategoryRepository;
import ua.edu.viti.military.repository.SupplyItemRepository;
import ua.edu.viti.military.repository.WarehouseRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
@Slf4j
@Service
@RequiredArgsConstructor
public class SupplyItemService {

    private final SupplyItemRepository supplyItemRepository;
    private final SupplyCategoryRepository supplyCategoryRepository;
    private final WarehouseRepository warehouseRepository;
    private final SupplyItemMapper itemMapper;  // ← Inject mapper
    // =======================================================================
    // CREATE
    // =======================================================================

    public SupplyItemResponseDTO create(SupplyItemCreateDTO dto) {
        log.info("Creating new supply item with batch number: {}", dto.getBatchNumber());

        // Перевірка унікальності
        if (supplyItemRepository.existsByBatchNumber(dto.getBatchNumber())) {
            throw new DuplicateResourceException("Batch number already exists");
        }

        // Category
        SupplyCategories category = supplyCategoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        // Warehouse (optional)
        Warehouse warehouse = null;
        if (dto.getWarehouseId() != null) {
            warehouse = warehouseRepository.findById(dto.getWarehouseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
        }

        // DTO → Entity
        SupplyItems item = itemMapper.toEntity(dto);

        // Поля, які не мапляться
        item.setCategory(category);
        item.setWarehouse(warehouse);
        item.setStatus(ItemStatus.IN_STOCK);

        SupplyItems saved = supplyItemRepository.save(item);

        // Entity → ResponseDTO
        return itemMapper.toResponseDTO(saved);
    }

    // =======================================================================
    // GET ONE
    // =======================================================================

    @Cacheable(value = "items", key = "#id", condition = "#result != null && #result.status.name() == 'IN_STOCK'")
    public SupplyItemResponseDTO getById(Long id) {
        SupplyItems item = supplyItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
        return itemMapper.toResponseDTO(item);
    }

    // =======================================================================
    // GET ALL
    // =======================================================================

    public List<SupplyItemResponseDTO> getAll(ItemStatus status, Long categoryId) {
        List<SupplyItems> items;

        if (status != null && categoryId != null) {
            items = supplyItemRepository.findByStatusAndCategoryId(status, categoryId);
        } else if (status != null) {
            items = supplyItemRepository.findByStatus(status);
        } else if (categoryId != null) {
            items = supplyItemRepository.findByCategoryId(categoryId);
        } else {
            items = supplyItemRepository.findAll();
        }

        return itemMapper.toResponseDTOList(items);  // ← Список
    }

    @Transactional
    public SupplyItemResponseDTO update(Long id, SupplyItemUpdateDTO dto) {
        SupplyItems item = supplyItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

        // Оновити через MapStruct (тільки non-null поля)
        itemMapper.updateEntityFromDTO(dto, item);

        // Якщо треба змінити warehouse
        if (dto.getWarehouseId() != null) {
            Warehouse warehouse = warehouseRepository.findById(dto.getWarehouseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
            item.setWarehouse(warehouse);
        }

        SupplyItems updated = supplyItemRepository.save(item);

        return itemMapper.toResponseDTO(updated);
    }


    // =======================================================================
    // FILTERS
    // =======================================================================

    @Transactional(readOnly = true)
    public List<SupplyItemResponseDTO> getByStatus(ItemStatus status) {
        return supplyItemRepository.findByStatus(status).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "items", key = "'category::' + #categoryId")
    public List<SupplyItemResponseDTO> getByCategory(Long categoryId) {
        return supplyItemRepository.findByCategoryId(categoryId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<SupplyItemResponseDTO> getByWarehouse(Long warehouseId) {
        return supplyItemRepository.findByWarehouseId(warehouseId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<SupplyItemResponseDTO> getLowStock(Integer threshold) {
        return supplyItemRepository.findByQuantityLessThan(threshold).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<SupplyItemResponseDTO> getExpiredBefore(LocalDate date) {
        return supplyItemRepository.findByExpirationDateBefore(date).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }


    // =======================================================================
    // DELETE
    // =======================================================================

    @Transactional
    @CacheEvict(value = "items", key = "#id")
    public void delete(Long id) {
        if (!supplyItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Матеріал не знайдено");
        }
        supplyItemRepository.deleteById(id);
    }

    // =======================================================================
    // MAPPING
    // =======================================================================

    private SupplyItemResponseDTO toResponseDTO(SupplyItems i) {
        return new SupplyItemResponseDTO(
                i.getId(),
                i.getName(),
                i.getBatchNumber(),
                toCategoryDTO(i.getCategory()),
                i.getQuantity(),
                i.getUnit(),
                i.getExpirationDate(),
                i.getHazardClass(),
                i.getStorageConditions(),
                i.getWarehouse() == null ? null : i.getWarehouse().getId(),
                i.getWarehouse() == null ? null : i.getWarehouse().getName(),
                i.getStatus(),
                i.getCreatedAt(),
                i.getUpdatedAt()
        );
    }

    private SupplyCategoryResponseDTO toCategoryDTO(SupplyCategories c) {
        return new SupplyCategoryResponseDTO(
                c.getId(),
                c.getName(),
                c.getCode(),
                c.getDescription(),
                c.getRequiresColdStorage(),
                c.getCreatedAt(),
                c.getUpdatedAt()
        );
    }
}
