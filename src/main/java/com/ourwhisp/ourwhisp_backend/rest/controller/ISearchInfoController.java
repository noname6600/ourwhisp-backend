package com.ourwhisp.ourwhisp_backend.rest.controller;

import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import com.ourwhisp.ourwhisp_backend.rest.filter.ISearchFilter;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface ISearchInfoController<ID, I, D, S> {
    @Operation(summary = "Search models")
    @GetMapping("/search")
    <S extends ISearchFilter> ResponseEntity<ApiResponse<Page<I>>> search(S searchFilter,
                                                                         @RequestParam(defaultValue = "0") Integer page,
                                                                         @RequestParam(defaultValue = "10") Integer size);
}
