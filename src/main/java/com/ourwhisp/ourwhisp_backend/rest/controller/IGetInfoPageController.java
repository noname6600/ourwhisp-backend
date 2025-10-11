package com.ourwhisp.ourwhisp_backend.rest.controller;

import com.ourwhisp.ourwhisp_backend.rest.filter.IFilter;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface IGetInfoPageController<ID, I, D, F extends IFilter> {
    @Operation(summary = "Get paged list of models")
    @GetMapping
    ResponseEntity<Page<I>> getPage(F filter,
                                    @RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "20") Integer size);
}

