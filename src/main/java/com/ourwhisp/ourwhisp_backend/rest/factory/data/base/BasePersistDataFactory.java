package com.ourwhisp.ourwhisp_backend.rest.factory.data.base;

import com.ourwhisp.ourwhisp_backend.rest.redis.BaseRedisHelper;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.IPersistDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.filter.ISearchFilter;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.IDataFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Generic base persist/data factory.
 *
 * Type parameters:
 * ID - external ID type used by IDataFactory (e.g. UUID)
 * I  - Info DTO
 * D  - Detail DTO
 * PK - entity primary key type (e.g. UUID, Long)
 * E  - JPA entity
 * R  - Repository type, must extend JpaRepository<E, PK>
 */
public abstract class BasePersistDataFactory<
        ID,
        I,
        D,
        PK,
        E,
        R extends MongoRepository<E, PK>>
        implements IPersistDataFactory<I, D, E>, IDataFactory<ID, I, D> {

    protected final R repository;

    @Autowired(required = false)
    protected BaseRedisHelper redis;

    protected BasePersistDataFactory(R repository) {
        this.repository = repository;
    }

    protected String cacheKey() {
        return this.getClass().getSimpleName().toLowerCase();
    }

    @Override
    public D findById(ID id) {
        if (id == null) return null;
        PK pk = castIdToPk(id);

        if (redis != null && redis.isReady()) {
            Object cached = redis.getHash(cacheKey(), pk.toString());
            if (cached != null) return convertToDetail((E) cached);
        }

        return repository.findById(pk)
                .map(entity -> {
                    if (redis != null && redis.isReady())
                        redis.putHash(cacheKey(), pk.toString(), entity, 600);
                    return convertToDetail(entity);
                })
                .orElse(null);
    }

    @Override
    public D create(D detail) {
        E entity = createConvertToEntity(detail);
        E saved = repository.save(entity);
        if (redis != null && redis.isReady())
            redis.putHash(cacheKey(), getEntityId(saved).toString(), saved, 600);
        return convertToDetail(saved);
    }

    @Override
    public D update(ID id, D detail) {
        PK pk = castIdToPk(id);
        E entity = repository.findById(pk)
                .orElseThrow(() -> new IllegalArgumentException("Entity not found: " + id));
        updateConvertToEntity(entity, detail);
        E saved = repository.save(entity);
        if (redis != null && redis.isReady())
            redis.putHash(cacheKey(), pk.toString(), saved, 600);
        return convertToDetail(saved);
    }

    @Override
    public void delete(ID id) {
        PK pk = castIdToPk(id);
        repository.deleteById(pk);
        if (redis != null && redis.isReady())
            redis.deleteHash(cacheKey(), pk.toString());
    }

    @SuppressWarnings("unchecked")
    protected PK castIdToPk(ID id) {
        return (PK) id;
    }

    protected abstract Object getEntityId(E entity);

    protected <T> Page<T> mapPage(Page<E> entities, Function<E, T> mapper) {
        List<T> content = entities.getContent().stream()
                .map(mapper)
                .collect(Collectors.toList());
        return new PageImpl<>(content, entities.getPageable(), entities.getTotalElements());
    }

    public abstract E createConvertToEntity(D detail);
    public abstract void updateConvertToEntity(E entity, D detail);
    public abstract D convertToDetail(E entity);
    public abstract I convertToInfo(E entity);
    public abstract <F extends ISearchFilter> Page<E> searchQuery(F search, Integer number, Integer size);

    public Long count() {
        return repository.count();
    }

}
