package auth.gateway.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponse {

    private String token;
    private String type = "Bearer";
    private Long expiresIn;
    private String refreshToken;

    public JwtResponse(String token) {
        this.token = token;
    }
}