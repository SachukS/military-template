package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.ItemCreateRequest;
import ua.edu.viti.warehouse.dto.request.ItemUpdateRequest;
import ua.edu.viti.warehouse.dto.response.ItemResponse;
import ua.edu.viti.warehouse.entity.Item;
import ua.edu.viti.warehouse.exception.BusinessRuleException;
import ua.edu.viti.warehouse.exception.ResourceNotFoundException;
import ua.edu.viti.warehouse.repository.ItemRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;

    @Override
    public ItemResponse create(ItemCreateRequest request) {
        if (itemRepository.existsBySku(request.getSku())) {
            throw new BusinessRuleException("Item with SKU already exists: " + request.getSku());
        }

        if (request.getQuantity() != null && request.getQuantity() < 0) {
            throw new BusinessRuleException("Quantity cannot be negative");
        }

        Item item = Item.builder()
                .sku(request.getSku())
                .name(request.getName())
                .quantity(request.getQuantity() == null ? 0 : request.getQuantity())
                .location(request.getLocation())
                .build();

        Item saved = itemRepository.save(item);
        log.info("Created Item: {} (id={})", saved.getSku(), saved.getId());
        return toResponse(saved);
    }

    @Override
    public ItemResponse getById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
        return toResponse(item);
    }

    @Override
    public List<ItemResponse> getAll() {
        return itemRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ItemResponse update(Long id, ItemUpdateRequest request) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));

        if (request.getQuantity() != null && request.getQuantity() < 0) {
            throw new BusinessRuleException("Quantity cannot be negative");
        }

        item.setName(request.getName());
        if (request.getQuantity() != null) item.setQuantity(request.getQuantity());
        item.setLocation(request.getLocation());

        Item updated = itemRepository.save(item);
        log.info("Updated Item: {} (id={})", updated.getSku(), updated.getId());
        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Item not found with id: " + id);
        }
        itemRepository.deleteById(id);
        log.info("Deleted Item id={}", id);
    }

    private ItemResponse toResponse(Item item) {
        return new ItemResponse(item.getId(), item.getSku(), item.getName(), item.getQuantity(), item.getLocation());
    }
}
