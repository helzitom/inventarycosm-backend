package com.cosmetics.inventarycosm_backend.producto;

import com.cosmetics.inventarycosm_backend.categoria.Categoria;
import com.cosmetics.inventarycosm_backend.common.exception.StockInsuficienteException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * Clase de la entidad productos
 */

//Es uan entidad
@Entity
//Para el constructoor vacio
@NoArgsConstructor(access = AccessLevel.PROTECTED )
//El nombre de la tala será productos
@Table(name = "productos")
public class Producto {

    // Etiqueta ID para el id del prdoucto, y que será la calve primaria (IDENTITY)
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Sku del producto, no puede ser nulo y debe ser único (no repetición)
    @Getter
    @Column(unique = true, nullable = false)
    private String sku;

    //Nombre del producto
    @Getter
    @Column(nullable = false)
    private String nombre;

    //Marca del producto
    @Getter
    private String marca;

    /**
     * Para la categoria, esta irá de "MUCHAS A UNA", debido a que
     * una categoría puede estar ligada a varios productos
     * */
    @Getter
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    /**
     * Cantidad de digitos totales en el precio: 10
     * Cantidad total de decimales: 2
     * NO NULOOOO*/
    @Getter
    @Column(name = "precio_venta", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioVenta;

    /**
     * Cantidad de digitos máx: 10
     * Cantidad de decimales máximos: 2
     * NO NULOOO */
    @Getter
    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal costo;

    @Getter
    @Column(name = "stock_actual", nullable = false)
    private int stockActual;

    @Getter
    @Column(name = "stock_minimo", nullable = false)
    private int stockMinimo;

    @Getter
    @Column(name = "fecha_vencimiento")
    private LocalDate fechaVencimiento;

    @Getter
    @Column(nullable = false)
    private boolean activo;

    @Getter
    @Column(name = "creado_en", nullable = false, updatable = false)
    private LocalDateTime creadoEn;

    @Getter
    @Column(name = "actualizado_en")
    private LocalDateTime actualizadoEn;


    public Producto(String sku, String nombre, String marca, Categoria categoria, BigDecimal precioVenta, BigDecimal costo, int stockMinimo, LocalDate fechaVencimiento) {

        //Validaciones importantes antes de
        validarSku(sku);
        validarNombre(nombre);
        validarCategoria(categoria);
        validarPrecios(precioVenta, costo);
        validarStockMinimo(stockMinimo);

        this.sku = sku;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precioVenta = precioVenta;
        this.costo = costo;
        this.stockMinimo = stockMinimo;
        this.fechaVencimiento = fechaVencimiento;
    }

    public void aumentarStock(int cantidad){
        validarCantidad(cantidad);
        this.stockActual += cantidad;
    }

    public void disminuirStock(int cantidad){
        validarCantidad(cantidad);
        if(this.stockActual < cantidad){
            throw new StockInsuficienteException("Stock insuficiente para " + sku + ". Disponible: " + stockActual
            + ", solicitado. " + cantidad);
        }

        this.stockActual -= cantidad;
    }

    public void activar(){

        this.activo = true;
    }

    public void desactivar(){
        this.activo = false;
    }

    @PrePersist
    protected void prePersist(){
        this.creadoEn = LocalDateTime.now();
        this.actualizadoEn = this.creadoEn;
        this.activo = true;
        this.stockActual = 0;
    }

    @PreUpdate
    protected void preUpdate(){
        this.actualizadoEn = LocalDateTime.now();
    }

    //Validador de SKU
    private void validarSku(String sku){
        if (sku.isBlank() || sku == null){
            throw new IllegalArgumentException("El SKU es obligatorio");
        }
    }

    //Validador de nombre
    private void validarNombre(String nombre){
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
    }

    //Validador de categoría
    private void validarCategoria(Categoria categoria){
        if (categoria == null){
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
    }

    //Validador de precios
    private void validarPrecios(BigDecimal precioVenta, BigDecimal costo){
        if (precioVenta == null || precioVenta.compareTo(BigDecimal.ZERO) <= 0){
            throw new  IllegalArgumentException("El precio venta debe ser mayor a 0");
        }
        if (costo == null || costo.compareTo(BigDecimal.ZERO) <= 0){
            throw new   IllegalArgumentException("El costo debe ser mayor a 0");
        }
    }

    //Validador de stock minimo
    private void validarStockMinimo(int stockMinimo){
        if (stockMinimo < 0){
            throw new IllegalArgumentException("El stock minimo debe ser mayor a 0");
        }
    }

    // Validador de cantidad
    private void validarCantidad(int cantidad){
        if (cantidad <= 0){
            throw new IllegalArgumentException("El cantidad debe ser mayor a 0");
        }
    }

    //Método para cambiar de categoria
    public void cambiarCategoria(Categoria categoria){
        if (categoria == null){
            throw new IllegalArgumentException("La categoria es obligatoria");
        }
        this.categoria = categoria;
    }

    public void actualizarDatos(String nombre, String marca, BigDecimal precioVenta,
                                BigDecimal costo, int stockMinimo, LocalDate fechaVencimiento) {
        validarNombre(nombre);
        validarPrecios(precioVenta, costo);
        validarStockMinimo(stockMinimo);

        this.nombre = nombre;
        this.marca = marca;
        this.precioVenta = precioVenta;
        this.costo = costo;
        this.stockMinimo = stockMinimo;
        this.fechaVencimiento = fechaVencimiento;
    }
}
