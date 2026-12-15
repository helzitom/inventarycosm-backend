package com.cosmetics.inventarycosm_backend.categoria.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank String nombre,
        String descripcion
) {
}