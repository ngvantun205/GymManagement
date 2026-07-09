package repository;

import exception.DuplicateException;
import exception.NotExistException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class GenericRepository<T, ID> implements IRepository<T, ID> {

    private final Map<ID, T> storage;

    public GenericRepository() {
        this.storage = new LinkedHashMap<>();
    }

    protected abstract ID getId(T entity);

    @Override
    public void create(T entity) throws Exception {
        ID id = getId(entity);
        if (storage.containsKey(id))
            throw new DuplicateException("Duplicate id: " + id);
        storage.put(id, entity);
    }

    @Override
    public List<T> readAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public T readById(ID id) throws Exception {
        return storage.get(id);
    }

    @Override
    public void update(ID id, T entity) throws Exception {
        if(storage.get(id) == null)
            throw new NotExistException("Cannot find id " + id);
        storage.put(id, entity);
    }

    @Override
    public void delete(ID id) throws Exception {
        if(storage.get(id) == null)
            throw new NotExistException("Cannot find id " + id);
        storage.remove(id);
    }
}
