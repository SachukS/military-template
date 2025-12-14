package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.warehouse.dto.request.SupplyItemUpdateDTO;
import ua.edu.viti.warehouse.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.warehouse.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.warehouse.entity.ItemStatus;
import ua.edu.viti.warehouse.entity.SupplyCategory;
import ua.edu.viti.warehouse.entity.SupplyItem;
import ua.edu.viti.warehouse.entity.Warehouse;
import ua.edu.viti.warehouse.exception.DuplicateResourceException;
import ua.edu.viti.warehouse.exception.ResourceNotFoundException;
import ua.edu.viti.warehouse.repository.SupplyCategoryRepository;
import ua.edu.viti.warehouse.repository.SupplyItemRepository;
import ua.edu.viti.warehouse.repository.WarehouseRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class SupplyItemService {

    private final SupplyItemRepository itemRepository;
    private final SupplyCategoryRepository categoryRepository;
    private final WarehouseRepository warehouseRepository;

    @Transactional
    @SuppressWarnings("null")
    public SupplyItemResponseDTO create(SupplyItemCreateDTO dto) {
        log.info("Creating new supply item with batch number: {}", dto.getBatchNumber());

        if (itemRepository.existsByBatchNumber(dto.getBatchNumber())) {
            throw new DuplicateResourceException(
                    "Матеріал з партією " + dto.getBatchNumber() + " вже існує"
            );
        }

        SupplyCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Категорію з ID " + dto.getCategoryId() + " не знайдено"
                ));

        Warehouse warehouse = null;
        if (dto.getWarehouseId() != null) {
            warehouse = warehouseRepository.findById(dto.getWarehouseId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Склад з ID " + dto.getWarehouseId() + " не знайдено"
                    ));
        }

        SupplyItem item = new SupplyItem();
        item.setName(dto.getName());
        item.setBatchNumber(dto.getBatchNumber());
        item.setCategory(category);
        item.setQuantity(dto.getQuantity());
        item.setUnit(dto.getUnit());
        item.setExpirationDate(dto.getExpirationDate());
        item.setHazardClass(dto.getHazardClass());
        item.setStorageConditions(dto.getStorageConditions());
        item.setWarehouse(warehouse);
        item.setStatus(ItemStatus.IN_STOCK);

        SupplyItem saved = itemRepository.save(item);
        log.info("Supply item created with ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    @SuppressWarnings("null")
    public SupplyItemResponseDTO getById(Long id) {
        log.debug("Fetching supply item with ID: {}", id);

        SupplyItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Матеріал з ID " + id + " не знайдено"
                ));

        return toResponseDTO(item);
    }

    public List<SupplyItemResponseDTO> getAll(ItemStatus status, Long categoryId) {
        log.debug("Fetching all items with status: {}, categoryId: {}", status, categoryId);

        List<SupplyItem> items;

        if (status != null && categoryId != null) {
            items = itemRepository.findByStatusAndCategoryId(status, categoryId);
        } else if (status != null) {
            items = itemRepository.findByStatus(status);
        } else if (categoryId != null) {
            items = itemRepository.findByCategoryId(categoryId);
        } else {
            items = itemRepository.findAll();
        }

        return items.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    @SuppressWarnings("null")
    public SupplyItemResponseDTO update(Long id, SupplyItemUpdateDTO dto) {
        log.info("Updating supply item with ID: {}", id);

        SupplyItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Матеріал з ID " + id + " не знайдено"
                ));

        if (dto.getName() != null) {
            item.setName(dto.getName());
        }
        if (dto.getQuantity() != null) {
            item.setQuantity(dto.getQuantity());
        }
        if (dto.getExpirationDate() != null) {
            item.setExpirationDate(dto.getExpirationDate());
        }
        if (dto.getStorageConditions() != null) {
            item.setStorageConditions(dto.getStorageConditions());
        }
        if (dto.getWarehouseId() != null) {
            Warehouse warehouse = warehouseRepository.findById(dto.getWarehouseId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Склад не знайдено"
                    ));
            item.setWarehouse(warehouse);
        }
        if (dto.getStatus() != null) {
            item.setStatus(dto.getStatus());
        }

        SupplyItem updated = itemRepository.save(item);
        log.info("Supply item with ID {} updated successfully", id);

        return toResponseDTO(updated);
    }

    @Transactional
    @SuppressWarnings("null")
    public void delete(Long id) {
        log.info("Deleting supply item with ID: {}", id);

        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Матеріал з ID " + id + " не знайдено"
            );
        }

        itemRepository.deleteById(id);
        log.info("Supply item with ID {} deleted successfully", id);
    }

    public List<SupplyItemResponseDTO> findExpiringSoon(int daysThreshold) {
        log.debug("Fetching items expiring in {} days", daysThreshold);

        LocalDate thresholdDate = LocalDate.now().plusDays(daysThreshold);

        List<SupplyItem> expiring = itemRepository.findByExpirationDateBefore(thresholdDate);

        return expiring.stream()
                .filter(item -> item.getExpirationDate() != null && item.getExpirationDate().isAfter(LocalDate.now()))
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    private SupplyItemResponseDTO toResponseDTO(SupplyItem entity) {
        SupplyItemResponseDTO dto = new SupplyItemResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setBatchNumber(entity.getBatchNumber());
        dto.setCategory(toCategoryDTO(entity.getCategory()));
        dto.setQuantity(entity.getQuantity());
        dto.setUnit(entity.getUnit());
        dto.setExpirationDate(entity.getExpirationDate());
        dto.setHazardClass(entity.getHazardClass());
        dto.setStorageConditions(entity.getStorageConditions());

        if (entity.getWarehouse() != null) {
            dto.setWarehouseId(entity.getWarehouse().getId());
            dto.setWarehouseName(entity.getWarehouse().getName());
        }

        dto.setStatus(entity.getStatus());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    private SupplyCategoryResponseDTO toCategoryDTO(SupplyCategory entity) {
        SupplyCategoryResponseDTO dto = new SupplyCategoryResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCode(entity.getCode());
        dto.setDescription(entity.getDescription());
        dto.setRequiresColdStorage(entity.getRequiresColdStorage());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
