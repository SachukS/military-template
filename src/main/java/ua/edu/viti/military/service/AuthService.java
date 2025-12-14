package ua.edu.viti.military.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.military.dto.request.LoginRequestDTO;
import ua.edu.viti.military.dto.request.RegisterRequestDTO;
import ua.edu.viti.military.dto.response.JwtResponseDTO;
import ua.edu.viti.military.model.entity.Role;
import ua.edu.viti.military.model.entity.User;
import ua.edu.viti.military.model.enums.RoleName;
import ua.edu.viti.military.repository.RoleRepository;
import ua.edu.viti.military.repository.UserRepository;
import ua.edu.viti.military.security.JwtProvider;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;

    @Transactional
    public JwtResponseDTO login(LoginRequestDTO dto) {
        log.info("User login attempt: {}", dto.getUsername());
        
        // 1. Автентифікація
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                dto.getUsername(),
                dto.getPassword()
            )
        );
        
        // 2. Встановити в SecurityContext
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        // 3. Генерувати JWT token
        String jwt = jwtProvider.generateToken((org.springframework.security.core.userdetails.UserDetails) authentication.getPrincipal());
        
        // 4. Отримати UserDetails
        var userDetails = (org.springframework.security.core.userdetails.UserDetails) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .toList();
        
        // 5. Отримати email
        User user = userRepository.findByUsername(userDetails.getUsername())
            .orElseThrow(() -> new RuntimeException("Користувача не знайдено"));
        
        log.info("User logged in successfully: {}", dto.getUsername());
        
        return JwtResponseDTO.builder()
            .token(jwt)
            .username(userDetails.getUsername())
            .email(user.getEmail())
            .roles(roles)
            .build();
    }

    @Transactional
    public String register(RegisterRequestDTO dto) {
        log.info("User registration attempt: {}", dto.getUsername());
        
        // 1. Перевірити що користувач не існує
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Ім'я користувача вже існує");
        }
        
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email вже зареєстрований");
        }
        
        // 2. Створити користувача
        User user = User.builder()
            .username(dto.getUsername())
            .email(dto.getEmail())
            .password(passwordEncoder.encode(dto.getPassword()))
            .fullName(dto.getFullName())
            .enabled(true)
            .build();
        
        // 3. Призначити ролі
        Set<Role> roles = new HashSet<>();
        
        if (dto.getRoles() == null || dto.getRoles().isEmpty()) {
            // За замовчуванням - ROLE_VIEWER
            Role viewerRole = roleRepository.findByName(RoleName.ROLE_VIEWER)
                .orElseThrow(() -> new RuntimeException("Роль VIEWER не знайдено"));
            roles.add(viewerRole);
        } else {
            // Призначити вказані ролі
            for (String roleName : dto.getRoles()) {
                try {
                    RoleName roleEnum = RoleName.valueOf(roleName);
                    Role role = roleRepository.findByName(roleEnum)
                        .orElseThrow(() -> new RuntimeException("Роль не знайдено: " + roleName));
                    roles.add(role);
                } catch (IllegalArgumentException e) {
                    log.warn("Invalid role name: {}", roleName);
                }
            }
        }
        
        user.setRoles(roles);
        
        // 4. Зберегти
        userRepository.save(user);
        
        log.info("User registered successfully: {}", dto.getUsername());
        
        return "Користувача зареєстровано успішно";
    }
}
