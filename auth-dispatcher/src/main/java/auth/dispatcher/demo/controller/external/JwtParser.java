package auth.dispatcher.demo.controller.external;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;

/**
 * JwtParser - класс для получения имени и правам пользователя из токена
 * */
@Component
public class JwtParser {

    @Value("${jwt.secret:mySecretKey123456789012345678901234567890}")
    private String secretString; // Тот же самый ключ!

    public AbstractMap.SimpleEntry<String, String> parseToken(String token) {
        if (token == null || token.isEmpty()) {
            return null; // Возвращаем null вместо исключения
        }

        SecretKey secretKey = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));

        // Раскрываем токен и получаем все данные
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey) // Тот же ключ
                .build()
                .parseClaimsJws(token)
                .getBody();

        return new AbstractMap.SimpleEntry<>(claims.get("sub", String.class), claims.get("role", String.class));
    }
}