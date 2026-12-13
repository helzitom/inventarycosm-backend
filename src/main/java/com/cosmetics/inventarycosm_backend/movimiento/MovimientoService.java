package com.cosmetics.inventarycosm_backend.movimiento;

import com.cosmetics.inventarycosm_backend.movimiento.dto.MovimientoRequest;
import com.cosmetics.inventarycosm_backend.movimiento.dto.MovimientoResponse;

import java.util.List;

public interface MovimientoService {

    MovimientoResponse registrar(MovimientoRequest request);

    List<MovimientoResponse> historialDeProducto(Long productoId);
}
