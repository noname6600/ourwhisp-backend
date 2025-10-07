package com.ourwhisp.ourwhisp_backend.factory.impl;

import com.ourwhisp.ourwhisp_backend.base.BasePersistDataFactory;
import com.ourwhisp.ourwhisp_backend.factory.IPersistMessageFactory;
import com.ourwhisp.ourwhisp_backend.model.Message;
import com.ourwhisp.ourwhisp_backend.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.model.MessageInfo;
import com.ourwhisp.ourwhisp_backend.repository.MessageRepository;
import org.springframework.stereotype.Component;

import java.util.List;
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
        return Message
                .builder()
                .id(detail.getId())
                .view(detail.getView())
                .creatAt(detail.getCreatedAt())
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

}