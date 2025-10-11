package com.ourwhisp.ourwhisp_backend.modules.collection.factory.impl;

import com.ourwhisp.ourwhisp_backend.exception.InvalidException;
import com.ourwhisp.ourwhisp_backend.modules.collection.entity.MessageCollection;
import com.ourwhisp.ourwhisp_backend.modules.collection.factory.IPersistMessageCollectionFactory;
import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionDetail;
import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionInfo;
import com.ourwhisp.ourwhisp_backend.modules.collection.repository.MessageCollectionRepository;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.base.BasePersistDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.filter.ISearchFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class MessageCollectionFactory extends
        BasePersistDataFactory<UUID, MessageCollectionInfo, MessageCollectionDetail, UUID, MessageCollection, MessageCollectionRepository> implements
        IPersistMessageCollectionFactory {


    /**
     * @param repository repository
     */
    protected MessageCollectionFactory(MessageCollectionRepository repository) {
        super(repository);
    }

    @Override
    public MessageCollection createConvertToEntity(MessageCollectionDetail detail) {
        return MessageCollection.builder()
                .sessionUUID(detail.getSessionUUID())
                .id(detail.getId())
                .messageIds(detail.getMessageIds())
                .build();
    }

    @Override
    public void updateConvertToEntity(MessageCollection entity, MessageCollectionDetail detail) {
        entity.setId(detail.getId());
        entity.setMessageIds(detail.getMessageIds());
        entity.setSessionUUID(detail.getSessionUUID());
    }

    @Override
    public MessageCollectionDetail convertToDetail(MessageCollection entity) {
        return MessageCollectionDetail
                .builder()
                .id(entity.getId())
                .sessionUUID(entity.getSessionUUID())
                .messageIds(entity.getMessageIds())
                .build();
    }

    @Override
    public MessageCollectionInfo convertToInfo(MessageCollection entity) {
        return convertToDetail(entity);
    }

    @Override
    protected Object getEntityId(MessageCollection entity) {
        return entity.getId();
    }

    @Override
    public <F extends ISearchFilter> Page<MessageCollection> searchQuery(F search, Integer number, Integer size) throws InvalidException {
        return null;
    }

    @Override
    public <S extends ISearchFilter> Page<MessageCollectionInfo> search(S filter, int page, int size) {
        return null;
    }
}