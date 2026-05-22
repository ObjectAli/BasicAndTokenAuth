package auth.dispatcher.demo.service;

import auth.dispatcher.demo.exceptions.RequestException;
import auth.dispatcher.demo.repository.DomainRepository;
import auth.dispatcher.demo.repository.UserDomainLinkRepository;
import auth.dispatcher.demo.repository.UserRepository;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Order(2)
public class GetUserPermissionService {

    UserRepository userRepository = new UserRepository();
    DomainRepository domainRepository = new DomainRepository();
    UserDomainLinkRepository userDomainLinkRepository = new UserDomainLinkRepository();

    public boolean userCanReadDomain(String userName, String domainName, String accessType) {
        Optional<auth.dispatcher.demo.dto.Domain> optDomain = domainRepository.findDomain(domainName);
        if (optDomain.isEmpty())
            throw new RequestException(String.format("Domain is not exists: %s", domainName ));

        Optional<auth.dispatcher.demo.dto.User> optUser = userRepository.findByName(userName);
        if (optUser.isEmpty())
            throw new RequestException(String.format("User is not exists: %s", userName ));

        return userDomainLinkRepository.linkIsExists(optUser.get().getId(), optDomain.get().getId(), accessType);
    }
}
