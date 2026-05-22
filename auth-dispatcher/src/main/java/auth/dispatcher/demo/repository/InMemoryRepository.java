package auth.dispatcher.demo.repository;

import java.util.List;

public interface InMemoryRepository<T> {

    List<T> findAll();

    void add(T obj);

    void delete(T obj);
}
