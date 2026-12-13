package com.cosmetics.inventarycosm_backend.producto.dto;

import com.cosmetics.inventarycosm_backend.producto.Producto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProductoResponse(
        Long id,
        String sku,
        String nombre,
        String marca,
        Long categoriaId,
        String categoriaNombre,
        BigDecimal precioVenta,
        BigDecimal costo,
        int stockActual,
        int stockMinimo,
        LocalDate vencimiento,
        boolean activo
) {
    public static ProductoResponse from(Producto producto){
        return new ProductoResponse(
                producto.getId(),
                producto.getSku(),
                producto.getNombre(),
                producto.getMarca(),
                producto.getCategoria().getId(),
                producto.getCategoria().getNombre(),
                producto.getPrecioVenta(),
                producto.getCosto(),
                producto.getStockActual(),
                producto.getStockMinimo(),
                producto.getFechaVencimiento(),
                producto.isActivo()
        );
    }
}
