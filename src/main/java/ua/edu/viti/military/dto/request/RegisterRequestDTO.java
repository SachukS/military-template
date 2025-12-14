package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDTO {
    
    @NotBlank(message = "Ім'я користувача обов'язкове")
    @Size(min = 3, max = 100, message = "Ім'я повинно бути від 3 до 100 символів")
    private String username;
    
    @NotBlank(message = "Email обов'язковий")
    @Email(message = "Email має бути правильного формату")
    private String email;
    
    @NotBlank(message = "Пароль обов'язковий")
    @Size(min = 6, message = "Пароль має бути мінімум 6 символів")
    private String password;
    
    @NotBlank(message = "Повне ім'я обов'язкове")
    @Size(max = 255, message = "Повне ім'я не може перевищувати 255 символів")
    private String fullName;
    
    private Set<String> roles;  // Назви ролей: ["ROLE_OPERATOR"]
}
