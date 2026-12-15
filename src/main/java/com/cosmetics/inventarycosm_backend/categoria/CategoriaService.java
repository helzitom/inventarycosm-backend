package com.cosmetics.inventarycosm_backend.categoria;

import com.cosmetics.inventarycosm_backend.categoria.dto.CategoriaRequest;
import com.cosmetics.inventarycosm_backend.categoria.dto.CategoriaResponse;

import java.util.List;

public interface CategoriaService {

    List<CategoriaResponse> listar();

    CategoriaResponse obtenerPorId(Long id);

    CategoriaResponse crear(CategoriaRequest request);

    CategoriaResponse actualizar(Long id, CategoriaRequest request);
}
