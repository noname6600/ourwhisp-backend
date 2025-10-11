package com.ourwhisp.ourwhisp_backend.modules.message.controller.impl;

import com.ourwhisp.ourwhisp_backend.rest.controller.base.BaseController;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.IDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.factory.response.IResponseFactory;
import com.ourwhisp.ourwhisp_backend.modules.message.controller.IMessageController;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageInfo;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class MessageController extends BaseController<UUID, MessageInfo, MessageDetail> implements IMessageController {

    protected MessageController(IResponseFactory iResponseFactory, IDataFactory<UUID, MessageInfo, MessageDetail> iDataFactory) {
        super(iResponseFactory, iDataFactory);
    }

}

