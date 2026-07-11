package com.scientistv08.reactive.controller;

import com.scientistv08.reactive.dto.ProductRequest;
import com.scientistv08.reactive.dto.ProductResponse;
import com.scientistv08.reactive.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public Flux<ProductResponse> getAllProducts() {
        return this.productService.getAllProducts();
    }

    @PostMapping
    public Mono<ProductResponse> createProduct(@RequestBody ProductRequest productRequest) {
        return this.productService.createProduct(productRequest);
    }

}
