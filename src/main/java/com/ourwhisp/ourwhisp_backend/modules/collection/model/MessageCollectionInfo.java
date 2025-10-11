package com.ourwhisp.ourwhisp_backend.modules.collection.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SuperBuilder(toBuilder = true)
public class MessageCollectionInfo {
    private String id ;

    private String sessionUUID;

    private Set<String> messageIds;

}
