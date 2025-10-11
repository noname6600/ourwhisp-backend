package com.ourwhisp.ourwhisp_backend.modules.message.controller;

import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageInfo;
import com.ourwhisp.ourwhisp_backend.modules.message.model.MessageFilter;
import com.ourwhisp.ourwhisp_backend.rest.controller.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

@RequestMapping("/api/message")
@Tag(name = "Messages", description = "Message Controller")
public interface IMessageController extends
        ICreateModelController<UUID, MessageInfo, MessageDetail>,
        IGetDetailByIdController<UUID, MessageInfo, MessageDetail>,
        IUpdateModelController<UUID, MessageInfo, MessageDetail>,
        ISearchInfoController<UUID, MessageInfo, MessageDetail, MessageFilter>,
        IDeleteModelByIdController<UUID, MessageInfo, MessageDetail> {
}
