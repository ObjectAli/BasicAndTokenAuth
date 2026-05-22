package auth.dispatcher.demo.service;

import auth.dispatcher.demo.dto.Domain;
import auth.dispatcher.demo.exceptions.RequestException;
import auth.dispatcher.demo.repository.DomainRepository;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Order(1)
public class GetDomainByNameUseCase {

    private final DomainRepository domainRepository = new DomainRepository();

    @PreAuthorize("hasPermission(#name, 'domain', 'read')")
    public Domain execute(String name){

        Optional<Domain> user = domainRepository.findByName(name);
        if(user.isEmpty())
            throw new RequestException("Domain %s does not exists");

        return user.get();
    }
}
