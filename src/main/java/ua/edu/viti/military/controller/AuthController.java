package ua.edu.viti.military.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.edu.viti.military.dto.request.LoginRequestDTO;
import ua.edu.viti.military.dto.request.RegisterRequestDTO;
import ua.edu.viti.military.dto.response.JwtResponseDTO;
import ua.edu.viti.military.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "API для автентифікації та реєстрації")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Автентифікація користувача за ім'ям та паролем")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успішно увійшли",
                    content = @Content(schema = @Schema(implementation = JwtResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Невірні облікові дані"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації")
    })
    public ResponseEntity<JwtResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        log.info("Login request: {}", dto.getUsername());
        JwtResponseDTO response = authService.login(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    @Operation(summary = "Register", description = "Реєстрація нового користувача")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Успішна реєстрація"),
            @ApiResponse(responseCode = "400", description = "Невірний вхід або користувач вже існує"),
            @ApiResponse(responseCode = "409", description = "Ім'я користувача або email вже займаний")
    })
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequestDTO dto) {
        log.info("Register request: {}", dto.getUsername());
        String result = authService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
}
