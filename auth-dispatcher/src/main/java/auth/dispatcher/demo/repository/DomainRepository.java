package auth.dispatcher.demo.repository;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DomainRepository implements InMemoryRepository<auth.dispatcher.demo.dto.Domain> {

    private static final List<auth.dispatcher.demo.dto.Domain> collections = new ArrayList<>();

    @Override
    public List<auth.dispatcher.demo.dto.Domain> findAll() {
        return collections;
    }

    @Override
    public void add(auth.dispatcher.demo.dto.Domain obj) {
        collections.add(obj);
    }

    @Override
    public void delete(auth.dispatcher.demo.dto.Domain obj) {
        collections.remove(obj);
    }

    public Optional<auth.dispatcher.demo.dto.Domain> findDomain(String name) {
        return collections.stream().filter(x -> x.getName().equals(name)).findFirst();
    }

    public Optional<auth.dispatcher.demo.dto.Domain> findByName(String name) {
        return collections.stream().filter(x -> x.getName()
                        .equals(name))
                .findFirst();
    }
}