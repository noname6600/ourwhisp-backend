package com.ourwhisp.ourwhisp_backend.modules.message.factory.impl;

import com.ourwhisp.ourwhisp_backend.rest.factory.data.base.BasePersistDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.filter.ISearchFilter;
import com.ourwhisp.ourwhisp_backend.exception.InvalidException;
import com.ourwhisp.ourwhisp_backend.modules.message.entity.Message;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageInfo;
import com.ourwhisp.ourwhisp_backend.modules.message.factory.IPersistMessageFactory;
import com.ourwhisp.ourwhisp_backend.modules.message.repository.MessageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.UUID;

@Component
public class MessageFactory extends
        BasePersistDataFactory<UUID, MessageInfo, MessageDetail, UUID, Message, MessageRepository> implements
        IPersistMessageFactory {


    /**
     * @param repository repository
     */
    protected MessageFactory(MessageRepository repository) {
        super(repository);
    }

    @Override
    public Message createConvertToEntity(MessageDetail detail) {
        return Message.builder()
                .id(detail.getId() != null ? detail.getId() : UUID.randomUUID().toString())
                .view(detail.getView() != null ? detail.getView() : 0)
                .creatAt(detail.getCreatedAt() != null ? detail.getCreatedAt() : Instant.now())
                .content(detail.getContent())
                .build();
    }

    @Override
    public void updateConvertToEntity(Message entity, MessageDetail detail) {
        entity.setId(detail.getId());
        entity.setContent(detail.getContent());
        entity.setCreatAt(detail.getCreatedAt());
        entity.setView(detail.getView());
    }

    @Override
    public MessageDetail convertToDetail(Message entity) {
        return MessageDetail
                .builder()
                .id(entity.getId())
                .createdAt(entity.getCreatAt())
                .view(entity.getView())
                .content(entity.getContent())
                .build();
    }

    @Override
    public MessageInfo convertToInfo(Message entity) {
        return convertToDetail(entity);
    }

    @Override
    protected Object getEntityId(Message entity) {
        return entity.getId();
    }

    @Override
    public <F extends ISearchFilter> Page<Message> searchQuery(F search, Integer number, Integer size) throws InvalidException {
        return repository.search(search.getSearchText(), PageRequest.of(number, size));
    }

    @Override
    public <S extends ISearchFilter> Page<MessageInfo> search(S filter, int page, int size) {
        return null;
    }
}