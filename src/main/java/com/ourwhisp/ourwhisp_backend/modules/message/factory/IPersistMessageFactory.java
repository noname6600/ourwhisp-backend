package com.ourwhisp.ourwhisp_backend.modules.message.factory;

import com.ourwhisp.ourwhisp_backend.rest.factory.data.IDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.IPersistDataFactory;
import com.ourwhisp.ourwhisp_backend.modules.message.entity.Message;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageInfo;

import java.util.UUID;

public interface IPersistMessageFactory extends
        IPersistDataFactory<MessageInfo, MessageDetail, Message>,
        IDataFactory<UUID, MessageInfo, MessageDetail> {

    Long count();
}
