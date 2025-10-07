package com.ourwhisp.ourwhisp_backend.base.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface ICreateModelController<ID, I, D> {
    @Operation(summary = "Create a new model")
    @PostMapping
    ResponseEntity<D> create(@RequestBody D detail);
}
