package com.ourwhisp.ourwhisp_backend.base.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface IGetDetailByIdController<ID, I, D> {
    @Operation(summary = "Get detail by ID")
    @GetMapping("/{id}")
    ResponseEntity<D> getDetailById(@PathVariable ID id);
}
