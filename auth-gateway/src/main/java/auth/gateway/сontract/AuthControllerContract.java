package auth.gateway.сontract;

import auth.gateway.model.LoginRequest;
import auth.gateway.model.ValidateTokenDto;
import org.springframework.http.ResponseEntity;

/**
 *  Описание контракта, какие методы должно предоставлять API для аутентификации и авторизации по токену
 */
public interface AuthControllerContract {

    ResponseEntity<?> token(LoginRequest request);

    ResponseEntity<?> validate(ValidateTokenDto token);
}