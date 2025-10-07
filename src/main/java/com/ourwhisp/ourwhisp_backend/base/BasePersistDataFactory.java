package com.ourwhisp.ourwhisp_backend.base;

import com.ourwhisp.ourwhisp_backend.base.controller.IFilter;
import com.ourwhisp.ourwhisp_backend.base.controller.ISearchFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.lang.NonNull;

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

    protected BasePersistDataFactory(R repository) {
        this.repository = repository;
    }


    @Override
    public D findById(ID id) {
        if (id == null) return null;
        PK pk = castIdToPk(id);
        return repository.findById(pk)
                .map(this::convertToDetail)
                .orElse(null);
    }

    @Override
    public List<I> findAll() {
        return repository.findAll()
                .stream()
                .map(this::convertToInfo)
                .collect(Collectors.toList());
    }

    @Override
    public D create(D detail) {
        if (detail == null) return null;
        E entity = createConvertToEntity(detail);
        E saved = repository.save(entity);
        return convertToDetail(saved);
    }

    @Override
    public D update(ID id, D detail) {
        if (id == null) throw new IllegalArgumentException("id is null");
        PK pk = castIdToPk(id);
        E entity = repository.findById(pk)
                .orElseThrow(() -> new IllegalArgumentException("Entity not found for id: " + id));
        updateConvertToEntity(entity, detail);
        E saved = repository.save(entity);
        return convertToDetail(saved);
    }

    @Override
    public void delete(ID id) {
        if (id == null) return;
        PK pk = castIdToPk(id);
        repository.deleteById(pk);
    }


    protected <F extends IFilter> Page<E> pageQuery(F filter, Integer number, Integer size) {
        int page = Math.max(0, number == null ? 0 : number);
        int s = Math.max(1, size == null ? 20 : size);
        return repository.findAll(PageRequest.of(page, s));
    }


    protected <F extends ISearchFilter> Page<E> searchQuery(F search, Integer number, Integer size) {
        @SuppressWarnings("unchecked")
        IFilter filter = (IFilter) search;
        return pageQuery(filter, number, size);
    }


    protected Page<D> mapPageToDetail(Page<E> entities) {
        return mapPage(entities, this::convertToDetail);
    }


    protected Page<I> mapPageToInfo(Page<E> entities) {
        return mapPage(entities, this::convertToInfo);
    }

    private <T> Page<T> mapPage(Page<E> entities, Function<E, T> mapper) {
        List<T> content = entities.getContent().stream()
                .map(mapper)
                .collect(Collectors.toList());
        return new PageImpl<>(content, entities.getPageable(), entities.getTotalElements());
    }


    public Long count() {
        return repository.count();
    }

    protected R getRepository() {
        return repository;
    }


    @SuppressWarnings("unchecked")
    protected PK castIdToPk(ID id) {
        return (PK) id;
    }


    @Override
    public abstract E createConvertToEntity(D detail);

    @Override
    public abstract void updateConvertToEntity(E entity, D detail);

    @Override
    public abstract D convertToDetail(E entity);

    @Override
    public abstract I convertToInfo(E entity);


    @NonNull
    protected Class<? extends D> getDetailClass() {
        throw new UnsupportedOperationException("getDetailClass not implemented");
    }

    @NonNull
    protected Class<? extends I> getInfoClass() {
        throw new UnsupportedOperationException("getInfoClass not implemented");
    }
}
