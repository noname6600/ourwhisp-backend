package com.ourwhisp.ourwhisp_backend.rest.controller;

import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface IUpdateModelController<ID, I, D> {
    @Operation(summary = "Update a model")
    @PutMapping("/{id}")
    ResponseEntity<ApiResponse<D>> update(@PathVariable ID id, @RequestBody D detail);
}

