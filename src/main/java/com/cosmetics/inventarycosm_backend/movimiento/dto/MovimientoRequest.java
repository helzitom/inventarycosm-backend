package com.cosmetics.inventarycosm_backend.movimiento.dto;

import com.cosmetics.inventarycosm_backend.movimiento.TipoMovimiento;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MovimientoRequest(

        @NotNull Long productoId,
        @NotNull TipoMovimiento tipo,
        @Positive int cantidad,
        String motivo
        ){

}
