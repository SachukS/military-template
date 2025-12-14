package ua.edu.viti.warehouse.entity;

public enum MovementType {
    ISSUE,      // Видача
    RETURN,     // Повернення
    WRITE_OFF,  // Списання
    TRANSFER    // Переміщення між складами
}