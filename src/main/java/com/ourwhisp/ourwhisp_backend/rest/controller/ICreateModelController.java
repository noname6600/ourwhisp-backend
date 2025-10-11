package com.ourwhisp.ourwhisp_backend.rest.controller;

import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface ICreateModelController<ID, I, D> {
    @Operation(summary = "Create a new model")
    @PostMapping
    ResponseEntity<ApiResponse<D>> create(@RequestBody D detail);
}
