package com.cosmetics.inventarycosm_backend.producto.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProductoRequest(
        @NotBlank String sku,
        @NotBlank String nombre,
        String marca,
        @NotNull Long categoriaId,
        @NotNull@DecimalMin("0.01")BigDecimal precioVenta,
        @NotNull@DecimalMin("0.01")BigDecimal costo,
        @PositiveOrZero int stockMinimo,
        LocalDate fechaVencimiento
){

}



