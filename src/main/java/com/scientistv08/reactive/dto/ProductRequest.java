package com.scientistv08.reactive.dto;

public record ProductRequest(
        String name,
        Double price,
        Integer quantity
) {
}
