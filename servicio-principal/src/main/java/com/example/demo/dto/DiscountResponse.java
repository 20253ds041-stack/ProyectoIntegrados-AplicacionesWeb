package com.example.demo.dto;

public record DiscountResponse(
        Double price,
        String category,
        Integer porcent,
        Double finalPrice
) {
}
