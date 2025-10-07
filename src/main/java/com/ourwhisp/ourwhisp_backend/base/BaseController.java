package com.ourwhisp.ourwhisp_backend.base;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public abstract class BaseController<ID, Info, Detail> {
    protected final IResponseFactory responseFactory;
    protected final IDataFactory<ID, Info, Detail> dataFactory;

    protected BaseController(IResponseFactory responseFactory,
                             IDataFactory<ID, Info, Detail> dataFactory) {
        this.responseFactory = responseFactory;
        this.dataFactory = dataFactory;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Detail> getDetailById(@PathVariable ID id) {
        Detail d = dataFactory.findById(id);
        if (d == null) return (ResponseEntity<Detail>) responseFactory.notFound("Not found");
        return responseFactory.ok(d);
    }

    @GetMapping
    public ResponseEntity<List<Info>> listAll() {
        return responseFactory.ok(dataFactory.findAll());
    }

    @PostMapping
    public ResponseEntity<Detail> create(@RequestBody Detail detail) {
        Detail d = dataFactory.create(detail);
        return responseFactory.created(d);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Detail> update(@PathVariable ID id, @RequestBody Detail detail) {
        Detail d = dataFactory.update(id, detail);
        return responseFactory.ok(d);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable ID id) {
        dataFactory.delete(id);
        return responseFactory.noContent();
    }
}

