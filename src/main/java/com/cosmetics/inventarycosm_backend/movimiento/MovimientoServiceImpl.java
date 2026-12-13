package com.cosmetics.inventarycosm_backend.movimiento;

import com.cosmetics.inventarycosm_backend.common.exception.RecursoNoEncontradoException;

import com.cosmetics.inventarycosm_backend.movimiento.dto.MovimientoRequest;
import com.cosmetics.inventarycosm_backend.movimiento.dto.MovimientoResponse;
import com.cosmetics.inventarycosm_backend.producto.Producto;
import com.cosmetics.inventarycosm_backend.producto.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoInventarioRepository movimientoRepository;
    private final ProductoRepository productoRepository;

    public MovimientoServiceImpl(MovimientoInventarioRepository movimientoRepository,
                                 ProductoRepository productoRepository) {
        this.movimientoRepository = movimientoRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public MovimientoResponse registrar(MovimientoRequest request) {
        Producto producto = buscarProductoOExcepcion(request.productoId());

        aplicarCambioDeStock(producto, request.tipo(), request.cantidad());

        MovimientoInventario movimiento = new MovimientoInventario(
                producto,
                request.tipo(),
                request.cantidad(),
                request.motivo()
        );

        return MovimientoResponse.from(movimientoRepository.save(movimiento));
    }


    @Override
    @Transactional(readOnly = true)
    public List<MovimientoResponse> historialDeProducto(Long productoId) {
        buscarProductoOExcepcion(productoId);

        return movimientoRepository.findByProductoIdOrderByFechaDesc(productoId).stream()
                .map(MovimientoResponse::from)
                .toList();
    }

    private void aplicarCambioDeStock(Producto producto, TipoMovimiento tipo, int cantidad) {
        switch (tipo) {
            case ENTRADA, AJUSTE -> producto.aumentarStock(cantidad);
            case SALIDA -> producto.disminuirStock(cantidad);
        }
    }

    private Producto buscarProductoOExcepcion(Long productoId) {
        return productoRepository.findById(productoId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el producto con id " + productoId));
    }
}