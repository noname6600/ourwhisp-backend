package com.ourwhisp.ourwhisp_backend.base;


import org.springframework.http.ResponseEntity;

public interface IResponseFactory {
    <T> ResponseEntity<T> ok(T body);
    <T> ResponseEntity<T> created(T body);
    ResponseEntity<Void> noContent();
    ResponseEntity<Object> notFound(String message);
}

