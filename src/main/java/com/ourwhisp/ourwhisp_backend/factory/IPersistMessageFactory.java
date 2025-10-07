package com.ourwhisp.ourwhisp_backend.factory;

import com.ourwhisp.ourwhisp_backend.base.IDataFactory;
import com.ourwhisp.ourwhisp_backend.base.IPersistDataFactory;
import com.ourwhisp.ourwhisp_backend.model.Message;
import com.ourwhisp.ourwhisp_backend.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.model.MessageInfo;

import java.util.UUID;

public interface IPersistMessageFactory extends
        IPersistDataFactory<MessageInfo, MessageDetail, Message>,
        IDataFactory<UUID, MessageInfo, MessageDetail> {

    Long count();
}
