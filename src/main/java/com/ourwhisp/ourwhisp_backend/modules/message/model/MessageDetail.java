package com.ourwhisp.ourwhisp_backend.modules.message.model;

import com.ourwhisp.ourwhisp_backend.modules.collection.model.MessageCollectionInfo;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder(toBuilder = true)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(callSuper = true)
public class MessageDetail extends MessageInfo {

}

