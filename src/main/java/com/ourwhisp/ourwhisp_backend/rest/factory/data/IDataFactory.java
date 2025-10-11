package com.ourwhisp.ourwhisp_backend.rest.factory.data;

import com.ourwhisp.ourwhisp_backend.rest.filter.ISearchFilter;
import org.springframework.data.domain.Page;

public interface IDataFactory<ID, Info, Detail> {
    Detail findById(ID id);
    //List<Info> findAll();
    Detail create(Detail detail);
    Detail update(ID id, Detail detail);
    void delete(ID id);
    <S extends ISearchFilter> Page<Info> search(S filter, int page, int size);
}
