package com.ourwhisp.ourwhisp_backend.rest.factory.response;


import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public interface IResponseFactory {
    <T> ResponseEntity<ApiResponse<T>> ok(T data, String message);
    <T> ResponseEntity<ApiResponse<T>> created(T data, String message);
    ResponseEntity<ApiResponse<Void>> noContent();
    <T> ResponseEntity<ApiResponse<T>> notFound(String message);
    ResponseEntity<ApiResponse<Object>> error(HttpStatus status, String message);
}

