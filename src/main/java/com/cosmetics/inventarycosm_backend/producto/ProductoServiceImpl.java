package com.cosmetics.inventarycosm_backend.producto;

import com.cosmetics.inventarycosm_backend.categoria.Categoria;
import com.cosmetics.inventarycosm_backend.categoria.CategoriaRepository;
import com.cosmetics.inventarycosm_backend.common.exception.ConflictoNegocioException;
import com.cosmetics.inventarycosm_backend.common.exception.RecursoNoEncontradoException;
import com.cosmetics.inventarycosm_backend.producto.dto.ProductoRequest;
import com.cosmetics.inventarycosm_backend.producto.dto.ProductoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository,
                               CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoResponse> listar(String texto, Long categoriaId, Pageable pageable) {
        boolean hayTexto = texto != null && !texto.isBlank();
        boolean hayCategoria = categoriaId != null;

        Page<Producto> pagina;
        if (hayTexto && hayCategoria) {
            pagina = productoRepository.buscarActivosPorTextoYCategoria(texto.trim(), categoriaId, pageable);
        } else if (hayTexto) {
            pagina = productoRepository.buscarActivosPorTexto(texto.trim(), pageable);
        } else if (hayCategoria) {
            pagina = productoRepository.findByActivoTrueAndCategoriaId(categoriaId, pageable);
        } else {
            pagina = productoRepository.findByActivoTrue(pageable);
        }

        return pagina.map(ProductoResponse::from);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponse obtenerPorId(Long id) {
        return ProductoResponse.from(buscarOExcepcion(id));
    }

    @Override
    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        if (productoRepository.existsBySku(request.sku())) {
            throw new ConflictoNegocioException("Ya existe un producto con SKU " + request.sku());
        }

        Categoria categoria = buscarCategoriaOExcepcion(request.categoriaId());

        Producto producto = new Producto(
                request.sku(),
                request.nombre(),
                request.marca(),
                categoria,
                request.precioVenta(),
                request.costo(),
                request.stockMinimo(),
                request.fechaVencimiento()
        );

        return ProductoResponse.from(productoRepository.save(producto));
    }

    @Override
    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto producto = buscarOExcepcion(id);

        if (!producto.getSku().equals(request.sku())) {
            throw new ConflictoNegocioException("El SKU de un producto no se puede modificar");
        }

        Categoria categoria = buscarCategoriaOExcepcion(request.categoriaId());

        producto.cambiarCategoria(categoria);
        producto.actualizarDatos(
                request.nombre(),
                request.marca(),
                request.precioVenta(),
                request.costo(),
                request.stockMinimo(),
                request.fechaVencimiento()
        );

        return ProductoResponse.from(producto);
    }

    @Override
    @Transactional
    public void desactivar(Long id) {
        buscarOExcepcion(id).desactivar();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarStockBajo() {
        return productoRepository.findStockBajo().stream()
                .map(ProductoResponse::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarPorVencer(int dias) {
        if (dias < 0) {
            throw new IllegalArgumentException("El número de días no puede ser negativo");
        }

        LocalDate hoy = LocalDate.now();
        return productoRepository.findPorVencer(hoy, hoy.plusDays(dias)).stream()
                .map(ProductoResponse::from)
                .toList();
    }

    private Producto buscarOExcepcion(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el producto con id " + id));
    }

    private Categoria buscarCategoriaOExcepcion(Long categoriaId) {
        return categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la categoría con id " + categoriaId));
    }
}