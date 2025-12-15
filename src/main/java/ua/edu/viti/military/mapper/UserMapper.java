package ua.edu.viti.military.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import ua.edu.viti.military.dto.request.RegisterRequest;
import ua.edu.viti.military.dto.response.AuthResponse;
import ua.edu.viti.military.entity.User;

@Mapper(componentModel = "spring")
@Component
public interface UserMapper {
    
    default User toEntity(RegisterRequest request) {
        if (request == null) {
            return null;
        }
        return User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .enabled(true)
                .build();
    }
    
    default AuthResponse toAuthResponse(User user) {
        if (user == null) {
            return null;
        }
        return AuthResponse.builder()
                .username(user.getUsername())
                .role(user.getRole() != null ? user.getRole().getName() : null)
                .token("")  // Token is set by AuthService
                .build();
    }
}
