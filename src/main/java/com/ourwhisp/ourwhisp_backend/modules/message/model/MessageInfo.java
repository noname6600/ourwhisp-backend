package com.ourwhisp.ourwhisp_backend.modules.message.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
public class MessageInfo {
    private String id;
    private Instant createdAt;
    private String content;
    private Long view;

}
