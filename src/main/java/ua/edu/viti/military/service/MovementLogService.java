package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.exception.ResourceNotFoundException;
import ua.edu.viti.military.model.entity.MovementLog;
import ua.edu.viti.military.model.entity.MilitaryUnit;
import ua.edu.viti.military.model.entity.Personnel;
import ua.edu.viti.military.repository.MovementLogRepository;
import ua.edu.viti.military.repository.MilitaryUnitRepository;
import ua.edu.viti.military.repository.PersonnelRepository;

import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

/**
 * Сервіс для управління логуванням переміщень персоналу
 * Ведення аудиту всіх переміщень, переведень, просувань
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MovementLogService {

    private static final Logger log = LoggerFactory.getLogger(MovementLogService.class);

    private final MovementLogRepository movementLogRepository;
    private final PersonnelRepository personnelRepository;
    private final MilitaryUnitRepository militaryUnitRepository;

    /**
     * Отримати всі записи про переміщення
     */
    public List<MovementLog> getAll() {
        log.debug("Отримання всіх записів про переміщення");
        return movementLogRepository.findAll();
    }

    /**
     * Отримати запис за ID
     */
    public MovementLog getById(Long id) {
        log.debug("Отримання запису про переміщення з ID: {}", id);
        return movementLogRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Запис про переміщення не знайдено з ID: " + id
            ));
    }

    /**
     * Отримати всі переміщення конкретного персоналу
     */
    public List<MovementLog> getPersonnelMovements(Long personnelId) {
        log.debug("Отримання переміщень персоналу з ID: {}", personnelId);
        // Перевіримо що персонал існує
        if (!personnelRepository.existsById(personnelId)) {
            throw new ResourceNotFoundException(
                "Персонал не знайдено з ID: " + personnelId
            );
        }
        return movementLogRepository.findByPersonnelId(personnelId);
    }

    /**
     * Отримати переміщення з певного підрозділу
     */
    public List<MovementLog> getMovementsFromUnit(Long fromUnitId) {
        log.debug("Отримання переміщень з підрозділу: {}", fromUnitId);
        return movementLogRepository.findByFromUnitId(fromUnitId);
    }

    /**
     * Отримати переміщення в певний підрозділ
     */
    public List<MovementLog> getMovementsToUnit(Long toUnitId) {
        log.debug("Отримання переміщень до підрозділу: {}", toUnitId);
        return movementLogRepository.findByToUnitId(toUnitId);
    }

    /**
     * Отримати переміщення за типом
     */
    public List<MovementLog> getMovementsByType(MovementLog.MovementType type) {
        log.debug("Отримання переміщень типу: {}", type);
        return movementLogRepository.findByMovementType(type);
    }

    /**
     * Отримати переміщення в діапазоні дат
     */
    public List<MovementLog> getMovementsBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("Отримання переміщень між {} та {}", startDate, endDate);
        return movementLogRepository.findMovementsBetweenDates(startDate, endDate);
    }

    /**
     * Отримати переміщення конкретного персоналу в діапазоні дат
     */
    public List<MovementLog> getPersonnelMovementsBetweenDates(
        Long personnelId,
        LocalDateTime startDate,
        LocalDateTime endDate
    ) {
        log.debug("Отримання переміщень персоналу {} між {} та {}", personnelId, startDate, endDate);
        return movementLogRepository.findPersonnelMovementsBetweenDates(personnelId, startDate, endDate);
    }

    /**
     * Отримати останнє переміщення персоналу
     */
    public MovementLog getLastMovement(Long personnelId) {
        log.debug("Отримання останнього переміщення персоналу: {}", personnelId);
        return movementLogRepository.findLastMovementForPersonnel(personnelId);
    }

    /**
     * Отримати кількість переміщень персоналу
     */
    public long getMovementCount(Long personnelId) {
        log.debug("Отримання кількості переміщень персоналу: {}", personnelId);
        return movementLogRepository.countByPersonnelId(personnelId);
    }

    /**
     * Зареєструвати переміщення (назначення на посаду)
     */
    @Transactional
    public MovementLog recordAssignment(
        Long personnelId,
        Long toUnitId,
        String reason,
        String createdBy
    ) {
        log.info("Реєстрація назначення персоналу {} до підрозділу {}", personnelId, toUnitId);

        Personnel personnel = personnelRepository.findById(personnelId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Персонал не знайдено з ID: " + personnelId
            ));

        MilitaryUnit toUnit = militaryUnitRepository.findById(toUnitId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Підрозділ не знайдено з ID: " + toUnitId
            ));

        MovementLog movement = MovementLog.builder()
            .personnel(personnel)
            .fromUnit(null) // Для першого назначення
            .toUnit(toUnit)
            .movementDate(LocalDateTime.now())
            .movementType(MovementLog.MovementType.ASSIGNMENT)
            .reason(reason)
            .createdBy(createdBy)
            .build();

        return movementLogRepository.save(movement);
    }

    /**
     * Зареєструвати передислокацію (переведення між підрозділами)
     */
    @Transactional
    public MovementLog recordTransfer(
        Long personnelId,
        Long fromUnitId,
        Long toUnitId,
        String reason,
        String createdBy
    ) {
        log.info("Реєстрація передислокації персоналу {} з {} до {}", 
            personnelId, fromUnitId, toUnitId);

        Personnel personnel = personnelRepository.findById(personnelId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Персонал не знайдено з ID: " + personnelId
            ));

        MilitaryUnit fromUnit = militaryUnitRepository.findById(fromUnitId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Підрозділ не знайдено з ID: " + fromUnitId
            ));

        MilitaryUnit toUnit = militaryUnitRepository.findById(toUnitId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Підрозділ не знайдено з ID: " + toUnitId
            ));

        MovementLog movement = MovementLog.builder()
            .personnel(personnel)
            .fromUnit(fromUnit)
            .toUnit(toUnit)
            .movementDate(LocalDateTime.now())
            .movementType(MovementLog.MovementType.TRANSFER)
            .reason(reason)
            .createdBy(createdBy)
            .build();

        return movementLogRepository.save(movement);
    }

    /**
     * Зареєструвати просування по службі (промоцію)
     */
    @Transactional
    public MovementLog recordPromotion(
        Long personnelId,
        String reason,
        String createdBy
    ) {
        log.info("Реєстрація просування персоналу: {}", personnelId);

        Personnel personnel = personnelRepository.findById(personnelId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Персонал не знайдено з ID: " + personnelId
            ));

        MovementLog movement = MovementLog.builder()
            .personnel(personnel)
            .fromUnit(personnel.getMilitaryUnit())
            .toUnit(personnel.getMilitaryUnit())
            .movementDate(LocalDateTime.now())
            .movementType(MovementLog.MovementType.PROMOTION)
            .reason(reason)
            .createdBy(createdBy)
            .build();

        return movementLogRepository.save(movement);
    }

    /**
     * Зареєструвати звільнення зі служби
     */
    @Transactional
    public MovementLog recordDischarge(
        Long personnelId,
        String reason,
        String createdBy
    ) {
        log.info("Реєстрація звільнення персоналу: {}", personnelId);

        Personnel personnel = personnelRepository.findById(personnelId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Персонал не знайдено з ID: " + personnelId
            ));

        MovementLog movement = MovementLog.builder()
            .personnel(personnel)
            .fromUnit(personnel.getMilitaryUnit())
            .toUnit(null)
            .movementDate(LocalDateTime.now())
            .movementType(MovementLog.MovementType.DISCHARGE)
            .reason(reason)
            .createdBy(createdBy)
            .build();

        return movementLogRepository.save(movement);
    }

    /**
     * Отримати статистику переміщень за місяць
     */
    public long getMovementsThisMonth() {
        LocalDateTime startOfMonth = LocalDateTime.now().with(TemporalAdjusters.firstDayOfMonth());
        LocalDateTime endOfMonth = LocalDateTime.now().with(TemporalAdjusters.lastDayOfMonth());
        return movementLogRepository.findMovementsBetweenDates(startOfMonth, endOfMonth).size();
    }
}
