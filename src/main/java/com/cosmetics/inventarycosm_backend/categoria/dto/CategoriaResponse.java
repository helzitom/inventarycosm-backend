package com.cosmetics.inventarycosm_backend.categoria.dto;

import com.cosmetics.inventarycosm_backend.categoria.Categoria;

public record CategoriaResponse(
        Long id,
        String nombre,
        String descripcion
) {

    public static CategoriaResponse from(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion()
        );
    }
}
