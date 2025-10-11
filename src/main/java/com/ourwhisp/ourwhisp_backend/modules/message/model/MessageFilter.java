package com.ourwhisp.ourwhisp_backend.modules.message.model;

import com.ourwhisp.ourwhisp_backend.rest.filter.ISearchFilter;
import lombok.Data;

@Data
public class MessageFilter implements ISearchFilter {
    private String sessionUUID;
    private String keyword;
    private String length;
    private Long minViews;

    @Override
    public String getSearchText() {
        return keyword;
    }
}
