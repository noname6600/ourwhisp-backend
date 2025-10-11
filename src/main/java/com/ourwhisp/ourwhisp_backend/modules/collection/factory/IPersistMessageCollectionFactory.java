package com.ourwhisp.ourwhisp_backend.modules.collection.factory;

import com.ourwhisp.ourwhisp_backend.modules.collection.entity.MessageCollection;
import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionDetail;
import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionInfo;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.IDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.factory.data.IPersistDataFactory;

import java.util.UUID;

public interface IPersistMessageCollectionFactory extends
        IPersistDataFactory<MessageCollectionInfo, MessageCollectionDetail, MessageCollection>,
        IDataFactory<UUID, MessageCollectionInfo, MessageCollectionDetail> {

    Long count();
}
