package auth.dispatcher.demo.service;

import auth.dispatcher.demo.dto.Domain;
import auth.dispatcher.demo.repository.DomainRepository;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Order(1)
public class GetAllDomainsUseCase {

    private final DomainRepository domainRepository = new DomainRepository();

    @PreAuthorize("hasPermission(null, 'domain', 'read')")
    public List<Domain> execute() {
        return domainRepository.findAll();
    }
}
