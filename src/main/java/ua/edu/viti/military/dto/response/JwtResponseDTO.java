package ua.edu.viti.military.dto.response;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
@Data @AllArgsConstructor
public class JwtResponseDTO {
    private String token;
    private String type;
    private String username;
    private String email;
    private List<String> roles;
}
