package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.dto.request.LoginRequest;
import ua.edu.viti.warehouse.dto.request.RegisterRequest;
import ua.edu.viti.warehouse.dto.response.AuthResponse;
import ua.edu.viti.warehouse.entity.Role;
import ua.edu.viti.warehouse.entity.User;
import ua.edu.viti.warehouse.exception.BusinessLogicException;
import ua.edu.viti.warehouse.exception.DuplicateResourceException;
import ua.edu.viti.warehouse.repository.RoleRepository;
import ua.edu.viti.warehouse.repository.UserRepository;
import ua.edu.viti.warehouse.security.JwtProvider;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Transactional
    public AuthResponse login(LoginRequest request) {
        log.info("Login attempt for user: {}", request.getUsername());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessLogicException("User not found"));

        String token = jwtProvider.generateToken(authentication);
        log.info("JWT token generated successfully for user: {}", request.getUsername());

        Set<String> roles = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        return AuthResponse.builder()
                .token(token)
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .roles(roles)
                .build();
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        log.info("Registration attempt for user: {}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        // Get VIEWER role as default
        Role viewerRole = roleRepository.findByName("ROLE_VIEWER")
                .orElseThrow(() -> new BusinessLogicException("ROLE_VIEWER not found"));

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .fullName(request.getFullName())
                .militaryRank(request.getMilitaryRank())
                .isActive(true)
                .roles(new HashSet<>(Set.of(viewerRole)))
                .build();

        user = userRepository.save(user);
        log.info("User registered successfully: {}", user.getUsername());

        // Generate token for newly registered user
        String token = jwtProvider.generateTokenFromUsername(user.getUsername());

        return AuthResponse.builder()
                .token(token)
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .roles(Set.of("ROLE_VIEWER"))
                .build();
    }
}
