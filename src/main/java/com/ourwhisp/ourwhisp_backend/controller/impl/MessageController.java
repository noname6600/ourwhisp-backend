package com.ourwhisp.ourwhisp_backend.controller.impl;

import com.ourwhisp.ourwhisp_backend.base.BaseController;
import com.ourwhisp.ourwhisp_backend.base.IDataFactory;
import com.ourwhisp.ourwhisp_backend.base.IResponseFactory;
import com.ourwhisp.ourwhisp_backend.controller.IMessageController;
import com.ourwhisp.ourwhisp_backend.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.model.MessageInfo;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class MessageController extends BaseController<UUID, MessageInfo, MessageDetail> implements IMessageController {

    protected MessageController(IResponseFactory iResponseFactory, IDataFactory<UUID, MessageInfo, MessageDetail> iDataFactory) {
        super(iResponseFactory, iDataFactory);
    }
}

