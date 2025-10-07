package com.ourwhisp.ourwhisp_backend.model;


import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MessageDetail extends MessageInfo {
    private String id;
    private Instant createdAt;
    private Long view;
}
