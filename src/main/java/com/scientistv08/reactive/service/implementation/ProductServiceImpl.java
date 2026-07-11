package com.scientistv08.reactive.service.implementation;

import com.scientistv08.reactive.dto.ProductRequest;
import com.scientistv08.reactive.dto.ProductResponse;
import com.scientistv08.reactive.entity.Product;
import com.scientistv08.reactive.repository.ProductRepository;
import com.scientistv08.reactive.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Mono<ProductResponse> createProduct(ProductRequest productRequest) {
        Product newProduct = Product.builder()
                .price(productRequest.price())
                .name(productRequest.name())
                .quantity(productRequest.quantity())
                .build();
        return this.productRepository.save(newProduct)
                .map(product -> new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getQuantity()));
    }

    @Override
    public Flux<ProductResponse> getAllProducts() {
        return this.productRepository.findAll().map(product -> new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getQuantity()));
    }
}
