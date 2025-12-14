package ua.edu.viti.military.model.enums;

/**
 * Enum для імен ролей системи
 * Spring Security вимагає префікс ROLE_
 */
public enum RoleName {
    ROLE_ADMIN,      // Повний доступ: створення, редагування, видалення
    ROLE_OPERATOR,   // Операції: видача, повернення, списання
    ROLE_VIEWER      // Тільки перегляд
}
