package com.example.demo.dto;

import java.util.List;

public record CategoryResponse(
        Long id,
        String category,
        List<ProductResponse> products
) {
}
