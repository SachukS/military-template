package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.MovementRequestDTO;
import ua.edu.viti.warehouse.dto.response.SupplyMovementResponseDTO;
import ua.edu.viti.warehouse.entity.*;
import ua.edu.viti.warehouse.exception.*;
import ua.edu.viti.warehouse.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class SupplyMovementService {

    private final SupplyMovementRepository movementRepository;
    private final SupplyItemRepository itemRepository;

    /**
     * Видача матеріалів
     *
     * Транзакція з REPEATABLE_READ для запобігання phantom reads
     */
    @Transactional(
            isolation = Isolation.REPEATABLE_READ,
            rollbackFor = Exception.class
    )
    @SuppressWarnings("null")
    public SupplyMovementResponseDTO issueItem(MovementRequestDTO dto) {
        log.info("Issuing item: itemId={}, quantity={}", dto.getItemId(), dto.getQuantity());

        // 1. Знайти матеріал (з pessimistic lock)
        SupplyItem item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Матеріал не знайдено"));

        // 2. Перевірити статус
        if (item.getStatus() != ItemStatus.IN_STOCK) {
            throw new BusinessLogicException("Матеріал не на складі (статус: " + item.getStatus() + ")");
        }

        // 3. Перевірити термін придатності
        if (item.getExpirationDate() != null &&
                item.getExpirationDate().isBefore(LocalDate.now())) {
            throw new BusinessLogicException("Не можна видати прострочений матеріал");
        }

        // 4. Перевірити наявність
        if (item.getQuantity() < dto.getQuantity()) {
            throw new BusinessLogicException(
                    String.format("Недостатньо матеріалів. Доступно: %d, запитано: %d",
                            item.getQuantity(), dto.getQuantity())
            );
        }

        // 5. Зменшити кількість
        item.setQuantity(item.getQuantity() - dto.getQuantity());

        // 6. Якщо кількість = 0, змінити статус
        if (item.getQuantity() == 0) {
            item.setStatus(ItemStatus.ISSUED);
        }

        itemRepository.save(item);

        // 7. Створити запис в журналі
        SupplyMovement movement = new SupplyMovement();
        movement.setItem(item);
        movement.setType(MovementType.ISSUE);
        movement.setQuantity(dto.getQuantity());
        movement.setRecipientName(dto.getRecipientName());
        movement.setRecipientUnit(dto.getRecipientUnit());
        movement.setNotes(dto.getNotes());
        movement.setPerformedBy(getCurrentUser());  // З Security Context (додамо пізніше)

        SupplyMovement saved = movementRepository.save(movement);

        log.info("Item issued successfully. Movement ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    /**
     * Повернення матеріалів
     */
    @Transactional(
            isolation = Isolation.REPEATABLE_READ,
            rollbackFor = Exception.class
    )
    @SuppressWarnings("null")
    public SupplyMovementResponseDTO returnItem(MovementRequestDTO dto) {
        log.info("Returning item: itemId={}, quantity={}", dto.getItemId(), dto.getQuantity());

        SupplyItem item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Матеріал не знайдено"));

        // Додати кількість назад
        item.setQuantity(item.getQuantity() + dto.getQuantity());
        item.setStatus(ItemStatus.IN_STOCK);

        itemRepository.save(item);

        // Створити запис в журналі
        SupplyMovement movement = new SupplyMovement();
        movement.setItem(item);
        movement.setType(MovementType.RETURN);
        movement.setQuantity(dto.getQuantity());
        movement.setNotes(dto.getNotes());
        movement.setPerformedBy(getCurrentUser());

        SupplyMovement saved = movementRepository.save(movement);

        log.info("Item returned successfully. Movement ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    /**
     * Списання по терміну придатності або пошкодження
     */
    @Transactional(rollbackFor = Exception.class)
    @SuppressWarnings("null")
    public SupplyMovementResponseDTO writeOffItem(MovementRequestDTO dto) {
        log.info("Writing off item: itemId={}, quantity={}", dto.getItemId(), dto.getQuantity());

        SupplyItem item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Матеріал не знайдено"));

        if (item.getQuantity() < dto.getQuantity()) {
            throw new BusinessLogicException("Недостатньо матеріалів для списання");
        }

        // Зменшити кількість
        item.setQuantity(item.getQuantity() - dto.getQuantity());

        if (item.getQuantity() == 0) {
            item.setStatus(ItemStatus.WRITTEN_OFF);
        }

        itemRepository.save(item);

        // Створити запис в журналі
        SupplyMovement movement = new SupplyMovement();
        movement.setItem(item);
        movement.setType(MovementType.WRITE_OFF);
        movement.setQuantity(dto.getQuantity());
        movement.setNotes(dto.getNotes());
        movement.setPerformedBy(getCurrentUser());

        SupplyMovement saved = movementRepository.save(movement);

        log.info("Item written off successfully. Movement ID: {}", saved.getId());

        return toResponseDTO(saved);
    }

    /**
     * Отримати історію операцій для матеріалу
     */
    public List<SupplyMovementResponseDTO> getItemHistory(Long itemId) {
        return movementRepository.findByItemIdOrderByPerformedAtDesc(itemId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    /**
     * Статистика за період
     */
    public Integer calculateIssuedQuantity(LocalDateTime start, LocalDateTime end) {
        Integer total = movementRepository.calculateTotalQuantity(
                MovementType.ISSUE, start, end
        );
        return total != null ? total : 0;
    }

    // Helper методи

    private String getCurrentUser() {
        // TODO: Отримати з Security Context після додавання JWT
        return "system";
    }

    private SupplyMovementResponseDTO toResponseDTO(SupplyMovement movement) {
        SupplyMovementResponseDTO dto = new SupplyMovementResponseDTO();
        dto.setId(movement.getId());
        dto.setItemId(movement.getItem().getId());
        dto.setItemName(movement.getItem().getName());
        dto.setItemBatchNumber(movement.getItem().getBatchNumber());
        dto.setType(movement.getType().toString());
        dto.setQuantity(movement.getQuantity());
        dto.setRecipientName(movement.getRecipientName());
        dto.setRecipientUnit(movement.getRecipientUnit());
        dto.setNotes(movement.getNotes());
        dto.setPerformedBy(movement.getPerformedBy());
        dto.setPerformedAt(movement.getPerformedAt());
        dto.setVersion(movement.getVersion());
        return dto;
    }
}