package com.example.demo.dto;

public record ProductResponse(
        Long id,
        Double price,
        Long idCategory,
        String categoryName,
        String name,
        Double finalPrice
) {
}
