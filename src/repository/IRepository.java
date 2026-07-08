package repository;

import java.util.List;

public interface IRepository<T, ID> {
    void create(T entity) throws Exception;
    List<T> readAll();
    T readById(ID id) throws Exception;
    void update(ID id, T entity) throws Exception;
    void delete(ID id) throws Exception;
}
