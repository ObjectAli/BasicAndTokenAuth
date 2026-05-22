package auth.dispatcher.demo.service;

import auth.dispatcher.demo.dto.User;
import auth.dispatcher.demo.repository.UserRepository;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Order(1)
public class GetAllUsersUseCase {

    private final UserRepository userRepository = new UserRepository();

    @PreAuthorize("hasPermission(null, 'user', 'read')")
    public List<User> execute(){
        return userRepository.findAll();
    }
}
