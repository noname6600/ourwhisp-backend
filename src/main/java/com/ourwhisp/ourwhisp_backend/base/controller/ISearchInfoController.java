package com.ourwhisp.ourwhisp_backend.base.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface ISearchInfoController<ID, I, D, S extends ISearchFilter> {
    @Operation(summary = "Search models")
    @GetMapping("/search")
    ResponseEntity<Page<I>> search(S searchFilter,
                                   @RequestParam(defaultValue = "0") Integer page,
                                   @RequestParam(defaultValue = "20") Integer size);
}
