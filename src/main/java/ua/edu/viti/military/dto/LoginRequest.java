package ua.edu.viti.military.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Login request with username and password")
public class LoginRequest {

    @Schema(description = "Username", example = "john_doe")
    private String username;

    @Schema(description = "Password", example = "secret123")
    private String password;
}
