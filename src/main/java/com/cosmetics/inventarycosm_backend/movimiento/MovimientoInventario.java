package com.cosmetics.inventarycosm_backend.movimiento;

import com.cosmetics.inventarycosm_backend.producto.Producto;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Getter
@Table(name = "movimientos_inventario")
public class MovimientoInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoMovimiento tipo;

    @Column(nullable = false)
    private int cantidad;

    private String motivo;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fecha;

    public MovimientoInventario(Producto producto, TipoMovimiento tipo, int cantidad, String motivo) {

        if (producto == null){
            throw new IllegalArgumentException("Producto no puede ser nulo");
        }

        if (tipo == null){
            throw  new IllegalArgumentException("Tipo no puede ser nulo");
        }

        if (cantidad <= 0){
            throw new IllegalArgumentException("Cantidad no puede ser menor a 0");
        }
        this.producto = producto;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.motivo = motivo;
        this.fecha = LocalDateTime.now();
    }
}
