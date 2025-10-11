package com.ourwhisp.ourwhisp_backend.modules.collection.controller.impl;

import com.ourwhisp.ourwhisp_backend.modules.collection.controller.IMessageCollectionController;
import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionDetail;
import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionInfo;
import com.ourwhisp.ourwhisp_backend.rest.controller.base.BaseController;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.IDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.factory.response.IResponseFactory;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class MessageCollectionController extends BaseController<UUID, MessageCollectionInfo, MessageCollectionDetail> implements IMessageCollectionController {

    protected MessageCollectionController(IResponseFactory iResponseFactory, IDataFactory<UUID, MessageCollectionInfo, MessageCollectionDetail> iDataFactory) {
        super(iResponseFactory, iDataFactory);
    }

}

