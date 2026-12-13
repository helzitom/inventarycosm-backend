package com.cosmetics.inventarycosm_backend.producto;

import com.cosmetics.inventarycosm_backend.producto.dto.ProductoRequest;
import com.cosmetics.inventarycosm_backend.producto.dto.ProductoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface ProductoService {

    Page<ProductoResponse> listar(String texto, Long categoriaId, Pageable pageable);

    ProductoResponse obtenerPorId(Long id);

    ProductoResponse crear(ProductoRequest request);

    ProductoResponse actualizar(Long id, ProductoRequest request);

    void desactivar(Long id);

    List<ProductoResponse> listarStockBajo();

    List<ProductoResponse> listarPorVencer(int dias);
}

