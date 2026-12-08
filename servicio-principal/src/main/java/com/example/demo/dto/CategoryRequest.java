package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;


public record CategoryRequest(
        @NotBlank(message = "Este campo es obligatorio")
        String category
) {
}
