package auth.dispatcher.demo.repository;

import auth.dispatcher.demo.dto.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository implements InMemoryRepository<User> {

    private static final List<User> collections = new ArrayList<>();

    @Override
    public List<User> findAll() {
        return collections;
    }

    @Override
    public void add(User obj){
        collections.add(obj);
    }

    @Override
    public void delete(User obj){
        collections.remove(obj);
    }

    public Optional<User> findByName(String name) {
        return collections.stream().filter(x -> x.getName()
                .equals(name))
                .findFirst();
    }
}