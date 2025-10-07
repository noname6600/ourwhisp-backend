package com.ourwhisp.ourwhisp_backend.controller;

import com.ourwhisp.ourwhisp_backend.base.controller.ICreateModelController;
import com.ourwhisp.ourwhisp_backend.base.controller.IDeleteModelByIdController;
import com.ourwhisp.ourwhisp_backend.base.controller.IGetDetailByIdController;
import com.ourwhisp.ourwhisp_backend.base.controller.IUpdateModelController;
import com.ourwhisp.ourwhisp_backend.model.MessageDetail;
import com.ourwhisp.ourwhisp_backend.model.MessageInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

@RequestMapping("/api/message")
@Tag(name = "Messages", description = "Message Controller")
public interface IMessageController extends
        ICreateModelController<UUID, MessageInfo, MessageDetail>,
        IGetDetailByIdController<UUID, MessageInfo, MessageDetail>,
        IUpdateModelController<UUID, MessageInfo, MessageDetail>,
        IDeleteModelByIdController<UUID, MessageInfo, MessageDetail> {
}
