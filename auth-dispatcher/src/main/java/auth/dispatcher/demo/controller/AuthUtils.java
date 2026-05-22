package auth.dispatcher.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.HashMap;
import java.util.Map;


/**
 * Вспомогательный класс, для формирования в выходном сигнале для REST API имени пользователя и типа аутентификации
 */
public class AuthUtils {

    private AuthUtils() {
    }

    private static final String USERNAME_CONST = "username";
    private static final String TYPE_CONST = "type";

    public static Map<String, String> getRequestAuthor(Authentication auth) {
        Map<String, String> result = new HashMap<>();
        if (auth == null) {
            result.put(TYPE_CONST, "Without authentication");
        } else if (auth.getPrincipal() instanceof UserDetails user) {
            result.put(TYPE_CONST, "BASIC");
            result.put(USERNAME_CONST, user.getUsername());
        } else if (auth.getCredentials() instanceof String jwt && jwt.equals("JWT")) {
            result.put(TYPE_CONST, "JWT");
            result.put(USERNAME_CONST, (String) auth.getPrincipal());
        } else {
            result.put(TYPE_CONST, "Unidentified");
            result.put(USERNAME_CONST, "Anonymous");
        }
        return result;
    }
}