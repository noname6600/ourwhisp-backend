package com.ourwhisp.ourwhisp_backend.rest.controller.base;


import com.ourwhisp.ourwhisp_backend.rest.factory.data.IDataFactory;
import com.ourwhisp.ourwhisp_backend.rest.factory.response.IResponseFactory;
import com.ourwhisp.ourwhisp_backend.rest.filter.ISearchFilter;
import com.ourwhisp.ourwhisp_backend.model.ApiResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


public abstract class BaseController<ID, Info, Detail> {
    protected final IResponseFactory responseFactory;
    protected final IDataFactory<ID, Info, Detail> dataFactory;

    protected BaseController(IResponseFactory responseFactory,
                             IDataFactory<ID, Info, Detail> dataFactory) {
        this.responseFactory = responseFactory;
        this.dataFactory = dataFactory;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Detail>> getDetailById(@PathVariable ID id) {
        Detail d = dataFactory.findById(id);
        if (d == null) return responseFactory.notFound("Not found");
        return responseFactory.ok(d,"Not found");
    }

//    @GetMapping
//    public ResponseEntity<List<Info>> listAll() {
//        return responseFactory.ok(dataFactory.findAll());
//    }

    @PostMapping
    public ResponseEntity<ApiResponse<Detail>> create(@RequestBody Detail detail) {
        Detail d = dataFactory.create(detail);
        return responseFactory.created(d,"Created success");
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Detail>> update(@PathVariable ID id, @RequestBody Detail detail) {
        Detail d = dataFactory.update(id, detail);
        return responseFactory.ok(d,"Updated success");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable ID id) {
        dataFactory.delete(id);
        return responseFactory.noContent();
    }

    @GetMapping("/search")
    public <S extends ISearchFilter> ResponseEntity<ApiResponse<Page<Info>>> search(
            @ParameterObject S filter,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        Page<Info> result = dataFactory.search(filter, page, size);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}

