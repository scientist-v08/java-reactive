package com.scientistv08.reactive.dto;

public record ProductResponse(
        Long id,
        String name,
        Double price,
        Integer quantity
) {
}
