package com.cosmetics.inventarycosm_backend.movimiento;

import com.cosmetics.inventarycosm_backend.movimiento.dto.MovimientoRequest;
import com.cosmetics.inventarycosm_backend.movimiento.dto.MovimientoResponse;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping
    public ResponseEntity<MovimientoResponse> registrar(@Valid @RequestBody MovimientoRequest request){
        MovimientoResponse registrado = movimientoService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(registrado);
    }

    @GetMapping
    public ResponseEntity<List<MovimientoResponse>> historialDelProducto(
            @RequestParam Long productoId){
        return ResponseEntity.ok(movimientoService.historialDeProducto(productoId));
    }

}
