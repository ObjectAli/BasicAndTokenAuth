package auth.dispatcher.demo.repository;

import auth.dispatcher.demo.dto.UserDomainLink;

import java.util.ArrayList;
import java.util.List;


public class UserDomainLinkRepository implements InMemoryRepository<UserDomainLink> {

    private static final List<UserDomainLink> collections = new ArrayList<>();

    @Override
    public List<UserDomainLink> findAll() {
        return collections;
    }

    @Override
    public void add(UserDomainLink obj){
        collections.add(obj);
    }

    @Override
    public void delete(UserDomainLink obj){
        collections.remove(obj);
    }

    public boolean linkIsExists(Long userId, Long domainId, String accessType){
        return collections.stream()
                .anyMatch(x -> x.userId().equals(userId) && x.domainId().equals(domainId) && x.accessType().equalsIgnoreCase(accessType));
    }
}