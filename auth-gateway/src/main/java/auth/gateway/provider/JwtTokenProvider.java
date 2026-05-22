package auth.gateway.provider;

import auth.gateway.model.config.GatewayUserDetailsImpl;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtTokenProvider {

    @Value("${jwt.secret:mySecretKey123456789012345678901234567890}")
    private String jwtSecret;

    @Value("${jwt.expiration:300000}") // 5 минут в миллисекундах
    private int jwtExpiration;

    /**
     * Получение ключа для подписи
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Генерация токена
     */
    public String generateToken(GatewayUserDetailsImpl user) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpiration);

        return Jwts.builder()
                .setSubject(user.getUsername())          // username
                .setIssuedAt(now)                        // время выдачи
                .setExpiration(expiryDate)               // время истечения
                .claim("role", user.getRole())
                .claim("description", user.getDescription())
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Валидация токена
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // Логируем ошибку валидации
            System.err.println("JWT validation failed: " + e.getMessage()); //replace to logger
            return false;
        }
    }

    /**
     * Извлечение username (для обновления токена)
     */
    public String getUsernameFromToken(String token) {
        Claims claims = getClaims(token);
        return claims.getSubject();
    }

    /**
     * Извлечение всех claims
     */
    public Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Проверка истечения срока
     */
    public boolean isTokenExpired(String token) {
        Date expiration = getClaims(token).getExpiration();
        return expiration.before(new Date());
    }

//    /**
//     * Обновление токена (увеличиваем срок)
//     */
//    public String refreshToken(String token) {
//        if (!validateToken(token)) {
//            throw new IllegalArgumentException("Invalid token");
//        }
//        String username = getUsernameFromToken(token);
//        return generateToken(username);
//    }

}
