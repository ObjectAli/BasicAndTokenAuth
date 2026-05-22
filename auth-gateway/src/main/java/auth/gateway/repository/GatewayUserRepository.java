package auth.gateway.repository;

import auth.gateway.model.GatewayUser;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class GatewayUserRepository {

    private static final List<GatewayUser> collections = new ArrayList<>();

    public List<GatewayUser> findAll() {
        return collections;
    }

    public void add(GatewayUser obj){
        collections.add(obj);
    }

    public void delete(GatewayUser obj){
        collections.remove(obj);
    }

    public Optional<GatewayUser> findByName(String name) {
        return collections.stream().filter(x -> x.getName()
                        .equals(name))
                .findFirst();
    }
}