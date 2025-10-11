package com.ourwhisp.ourwhisp_backend.rest.factory.response.base;

import com.ourwhisp.ourwhisp_backend.rest.factory.response.IResponseFactory;
import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class BaseResponseFactory implements IResponseFactory {


    @Override
    public <T> ResponseEntity<ApiResponse<T>> ok(T data, String message) {
        return ResponseEntity.ok(ApiResponse.success(data,message));
    }

    @Override
    public <T> ResponseEntity<ApiResponse<T>> created(T body, String message) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(body, message));
    }

    @Override
    public ResponseEntity<ApiResponse<Void>> noContent() {
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<ApiResponse<Object>> notFound(String message) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(message));
    }

    @Override
    public ResponseEntity<ApiResponse<Object>> error(HttpStatus status, String message) {
        return ResponseEntity.status(status)
                .body(ApiResponse.error(message));
    }

}
