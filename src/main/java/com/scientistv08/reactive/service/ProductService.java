package com.scientistv08.reactive.service;

import com.scientistv08.reactive.dto.ProductRequest;
import com.scientistv08.reactive.dto.ProductResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    public Mono<ProductResponse> createProduct(ProductRequest productRequest);
    public Flux<ProductResponse> getAllProducts();
}
