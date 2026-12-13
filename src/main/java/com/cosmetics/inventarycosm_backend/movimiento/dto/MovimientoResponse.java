package com.cosmetics.inventarycosm_backend.movimiento.dto;

import com.cosmetics.inventarycosm_backend.movimiento.MovimientoInventario;
import com.cosmetics.inventarycosm_backend.movimiento.TipoMovimiento;

import java.time.LocalDateTime;

public record MovimientoResponse(
        Long id,
        Long productoId,
        String productoSku,
        String productoNombre,
        TipoMovimiento tipo,
        int cantidad,
        String motivo,
        LocalDateTime fecha
) {

    public static MovimientoResponse from(MovimientoInventario movimiento){
        return new MovimientoResponse(
                movimiento.getId(),
                movimiento.getProducto().getId(),
                movimiento.getProducto().getSku(),
                movimiento.getProducto().getNombre(),
                movimiento.getTipo(),
                movimiento.getCantidad(),
                movimiento.getMotivo(),
                movimiento.getFecha()
        );
    }
}
