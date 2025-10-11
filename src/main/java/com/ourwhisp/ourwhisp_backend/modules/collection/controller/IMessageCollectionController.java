package com.ourwhisp.ourwhisp_backend.modules.collection.controller;

import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionDetail;
import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionInfo;
import com.ourwhisp.ourwhisp_backend.rest.controller.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

@RequestMapping("/api/collection")
@Tag(name = "Collection", description = "Collection Controller")
public interface IMessageCollectionController extends
        ICreateModelController<UUID, MessageCollectionInfo, MessageCollectionDetail>,
        IGetDetailByIdController<UUID, MessageCollectionInfo, MessageCollectionDetail>,
        IUpdateModelController<UUID, MessageCollectionInfo, MessageCollectionDetail>,
        IDeleteModelByIdController<UUID, MessageCollectionInfo, MessageCollectionDetail> {
}
