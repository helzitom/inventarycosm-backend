package com.cosmetics.inventarycosm_backend.producto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    public Optional<Producto> findBySku(String sku);

    boolean existsBySku(String sku);

    Page<Producto> findByActivoTrue(Pageable pageable);

    Page<Producto> findByActivoTrueAndCategoriaId(Long categoriaId, Pageable pageable);

    @Query("""
            SELECT p FROM Producto p
            WHERE p.activo = true
              AND (LOWER(p.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
                   OR LOWER(p.sku) LIKE LOWER(CONCAT('%', :texto, '%')))
            """)
    Page<Producto> buscarActivosPorTexto(String texto, Pageable pageable);

    @Query("""
        SELECT p FROM Producto p
        WHERE p.activo = true
          AND p.categoria.id = :categoriaId
          AND (LOWER(p.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(p.sku) LIKE LOWER(CONCAT('%', :texto, '%')))
        """)
    Page<Producto> buscarActivosPorTextoYCategoria(@Param("texto") String texto,
                                                   @Param("categoriaId") Long categoriaId,
                                                   Pageable pageable);

    @Query("""
            SELECT p FROM Producto p
            WHERE p.activo = true
              AND p.stockActual <= p.stockMinimo
            ORDER BY p.stockActual ASC
            """)
    List<Producto> findStockBajo();

    @Query("""
            SELECT p FROM Producto p
            WHERE p.activo = true
              AND p.fechaVencimiento BETWEEN :desde AND :hasta
            ORDER BY p.fechaVencimiento ASC
            """)
    List<Producto> findPorVencer(@Param("desde") LocalDate desde,
                                 @Param("hasta") LocalDate hasta);
}
