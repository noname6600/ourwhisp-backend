package com.ourwhisp.ourwhisp_backend.rest.factory.data;

public interface IPersistDataFactory<Info, Detail, Entity> {
    Entity createConvertToEntity(Detail detail) ;
    void updateConvertToEntity(Entity entity, Detail detail);
    Detail convertToDetail(Entity entity);
    Info convertToInfo(Entity entity);
}
