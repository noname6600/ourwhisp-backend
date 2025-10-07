package com.ourwhisp.ourwhisp_backend.base.controller;

import com.ourwhisp.ourwhisp_backend.base.IResponseFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ResponseFactory implements IResponseFactory {

    @Override
    public <T> ResponseEntity<T> ok(T body) {
        return ResponseEntity.ok(body);
    }

    @Override
    public <T> ResponseEntity<T> created(T body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @Override
    public ResponseEntity<Void> noContent() {
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Object> notFound(String message) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
    }
}
