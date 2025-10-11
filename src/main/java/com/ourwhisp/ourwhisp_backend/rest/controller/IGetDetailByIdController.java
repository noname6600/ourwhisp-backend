package com.ourwhisp.ourwhisp_backend.rest.controller;

import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface IGetDetailByIdController<ID, I, D> {
    @Operation(summary = "Get detail by ID")
    @GetMapping("/{id}")
    ResponseEntity<ApiResponse<D>> getDetailById(@PathVariable ID id);
}
