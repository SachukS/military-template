package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.SupplyItemCreateDTO;
import ua.edu.viti.military.dto.response.SupplyCategoryResponseDTO;
import ua.edu.viti.military.dto.response.SupplyItemResponseDTO;
import ua.edu.viti.military.entity.*;
import ua.edu.viti.military.exception.*;
import ua.edu.viti.military.repository.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupplyItemService {
    private final SupplyItemRepository itemRepository;
    private final SupplyCategoryRepository categoryRepository;

    @Transactional
    public SupplyItemResponseDTO create(SupplyItemCreateDTO dto) {
        if (itemRepository.existsByBatchNumber(dto.getBatchNumber())) {
            throw new DuplicateResourceException("Партія з таким номером вже існує");
        }
        SupplyItem item = new SupplyItem();
        item.setStatus(ItemStatus.IN_STOCK);
        updateEntityFromDto(item, dto);
        return toDTO(itemRepository.save(item));
    }

    public List<SupplyItemResponseDTO> getAll() {
        return itemRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public SupplyItemResponseDTO getById(Long id) {
        SupplyItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Майно з ID " + id + " не знайдено"));
        return toDTO(item);
    }

    @Transactional
    public SupplyItemResponseDTO update(Long id, SupplyItemCreateDTO dto) {
        SupplyItem item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Майно не знайдено"));

        if (!item.getBatchNumber().equals(dto.getBatchNumber()) && itemRepository.existsByBatchNumber(dto.getBatchNumber())) {
            throw new DuplicateResourceException("Номер партії вже зайнятий");
        }

        updateEntityFromDto(item, dto);
        return toDTO(itemRepository.save(item));
    }

    @Transactional
    public void delete(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Майно не знайдено");
        }
        itemRepository.deleteById(id);
    }

    private void updateEntityFromDto(SupplyItem item, SupplyItemCreateDTO dto) {
        SupplyCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Категорію не знайдено"));
        
        item.setName(dto.getName());
        item.setBatchNumber(dto.getBatchNumber());
        item.setCategory(category);
        item.setQuantity(dto.getQuantity());
        item.setUnit(dto.getUnit());
        item.setExpirationDate(dto.getExpirationDate());
        item.setHazardClass(dto.getHazardClass());
        item.setStorageConditions(dto.getStorageConditions());
        // Статус при простому оновленні не чіпаємо або залишаємо як є, якщо не передано інше
    }

    private SupplyItemResponseDTO toDTO(SupplyItem item) {
        SupplyItemResponseDTO dto = new SupplyItemResponseDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setBatchNumber(item.getBatchNumber());
        dto.setQuantity(item.getQuantity());
        dto.setUnit(item.getUnit());
        dto.setExpirationDate(item.getExpirationDate());
        dto.setHazardClass(item.getHazardClass());
        dto.setStorageConditions(item.getStorageConditions());
        dto.setStatus(item.getStatus());
        dto.setCreatedAt(item.getCreatedAt());
        dto.setUpdatedAt(item.getUpdatedAt());

        SupplyCategory cat = item.getCategory();
        SupplyCategoryResponseDTO catDto = new SupplyCategoryResponseDTO();
        catDto.setId(cat.getId());
        catDto.setName(cat.getName());
        catDto.setCode(cat.getCode());
        catDto.setDescription(cat.getDescription());
        catDto.setRequiresColdStorage(cat.getRequiresColdStorage());
        dto.setCategory(catDto);
        
        return dto;
    }
}
