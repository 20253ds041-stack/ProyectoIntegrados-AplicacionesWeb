package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductRequest(
        @NotBlank(message="Este campo es obligatorio")
        String name,
        @Positive(message = "Este campo debe ser mayor a 0")
        @NotNull(message = "Este campo es obligatorio")
        Double price,
        @NotNull(message = "Este campo es obligatorio")
        Long idCategory
) {
}
