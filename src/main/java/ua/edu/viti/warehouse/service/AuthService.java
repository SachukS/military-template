package ua.edu.viti.warehouse.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.viti.warehouse.config.JwtTokenProvider;
import ua.edu.viti.warehouse.dto.request.LoginRequest;
import ua.edu.viti.warehouse.dto.request.RegisterRequest;
import ua.edu.viti.warehouse.dto.response.AuthResponse;
import ua.edu.viti.warehouse.entity.Role;
import ua.edu.viti.warehouse.entity.RoleName;
import ua.edu.viti.warehouse.entity.User;
import ua.edu.viti.warehouse.repository.RoleRepository;
import ua.edu.viti.warehouse.repository.UserRepository;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public AuthResponse login(LoginRequest request) {
        log.info("User login attempt: {}", request.getUsername());
        
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtTokenProvider.generateToken(request.getUsername());
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String[] roles = user.getRoles().stream()
                .map(role -> role.getName().name())
                .toArray(String[]::new);

        log.info("User logged in successfully: {}", request.getUsername());
        return new AuthResponse(token, user.getUsername(), user.getFullName(), user.getEmail(), roles);
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        log.info("User registration attempt: {}", request.getUsername());
        
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setRank(request.getRank());
        user.setIsActive(true);

        // Assign VIEWER role by default
        Set<Role> roles = new HashSet<>();
        Role viewerRole = roleRepository.findByName(RoleName.ROLE_VIEWER)
                .orElseThrow(() -> new RuntimeException("Default role not found"));
        roles.add(viewerRole);
        user.setRoles(roles);

        user = userRepository.save(user);

        String token = jwtTokenProvider.generateToken(user.getUsername());

        String[] roleNames = user.getRoles().stream()
                .map(role -> role.getName().name())
                .toArray(String[]::new);

        log.info("User registered successfully: {}", request.getUsername());
        return new AuthResponse(token, user.getUsername(), user.getFullName(), user.getEmail(), roleNames);
    }
}
