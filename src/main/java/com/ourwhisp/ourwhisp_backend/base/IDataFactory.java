package com.ourwhisp.ourwhisp_backend.base;

import java.util.List;

public interface IDataFactory<ID, Info, Detail> {
    Detail findById(ID id);
    List<Info> findAll();
    Detail create(Detail detail);
    Detail update(ID id, Detail detail);
    void delete(ID id);
}
