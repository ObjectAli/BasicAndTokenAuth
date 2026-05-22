package auth.dispatcher.demo.service;

import auth.dispatcher.demo.dto.User;
import auth.dispatcher.demo.exceptions.RequestException;
import auth.dispatcher.demo.repository.UserRepository;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Order(1)
public class GetUserByNameUseCase {

    private final UserRepository userRepository = new UserRepository();

    @PreAuthorize("hasPermission(#name, 'user', 'read')")
    public User execute(String name){

        Optional<User> user = userRepository.findByName(name);
        if(user.isEmpty())
            throw new RequestException("User %s does not exists");

        return user.get();
    }
}
