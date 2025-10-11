package com.ourwhisp.ourwhisp_backend.rest.controller;

import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface IDeleteModelByIdController<ID, I, D> {
    @Operation(summary = "Delete by ID")
    @DeleteMapping("/{id}")
    ResponseEntity<ApiResponse<Void>> delete(@PathVariable ID id);
}
