package auth.gateway.controller;

import auth.gateway.model.JwtResponse;
import auth.gateway.model.LoginRequest;
import auth.gateway.model.ValidateTokenDto;
import auth.gateway.model.config.GatewayUserDetailsImpl;
import auth.gateway.provider.JwtTokenProvider;
import auth.gateway.repository.GatewayUserRepository;
import auth.gateway.сontract.AuthControllerContract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/auth-gateway")
public class AuthController implements AuthControllerContract {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    @Autowired
    private GatewayUserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> token(@RequestBody LoginRequest request) {
        // 1. Проверяем логин/пароль
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        if (auth.isAuthenticated()) {
            // 2. Аутентификация успешна - генерируем JWT
            Optional<GatewayUserDetailsImpl> user = userRepository.findByName(request.getUsername()).map(GatewayUserDetailsImpl::new);
            if (user.isPresent()) {
                String token = jwtTokenProvider.generateToken(user.get());

                // 3. Отдаем токен клиенту
                return ResponseEntity.ok(new JwtResponse(token));
            }
        }

        return ResponseEntity.badRequest().body("Authentication is failed");
    }

    //Сделаю пока без проверки валидности токена
    @PostMapping
    public ResponseEntity<?> validate(@RequestBody ValidateTokenDto tokenDto){
        return null;
    }
}
