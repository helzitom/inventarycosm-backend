package com.cosmetics.inventarycosm_backend.producto;

import com.cosmetics.inventarycosm_backend.producto.dto.ProductoRequest;
import com.cosmetics.inventarycosm_backend.producto.dto.ProductoResponse;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }


    /**
     * Método GET para listar a los productos en /api/productos
     * q = en caso de incluir alguna consulta o busqueda en los productos, si es vacia ( null) devuelve
     * todos los productos
     * categoriaId = tambien se puede buscar por categoria id (también es opcional)
     * pageable = paginación  ( pagina ,tamaño y orden)
     */
    @GetMapping
    public ResponseEntity<Page<ProductoResponse>> listar(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long categoriaId,
            Pageable pageable
    ) {
        return ResponseEntity.ok((productoService.listar(q, categoriaId, pageable)));
    }

    /**
     * Método GET para obtener el producto por Id
     * productoId = variable obtenida de {id} la cual representa al ID del producto
     * en la URL
     * Se retorna el producto de la id ingresada
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    /**
     * Método POST para crear productos
     * Se valida con el @Valid (NO SE INGRESA AL MÉTODO SI ES QUE NO SE CUMPLE CON EL FORMATO)
     * El RequestBody sale del Producto request (DTO)
     * creado = Creación del producto desde el método crear() definido en el productoService
     * Se retorn el estado de la petición (201 CREADO) si todo sale bien
     */
    @PostMapping()
    public ResponseEntity<ProductoResponse> crear(@Valid @RequestBody ProductoRequest request) {
        ProductoResponse creado = productoService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    /**
     * Método PUT para actualizar un producto según id
     * productoId = Extraido de la URL, será la id del producto el cuál se actualizará
     * @Valid = para validar antes de ingresar al método actualización ( se detiene si el formato es inválido)
     * request = el conjunto de cambios a actualizar en el producto
     * Se retorna el estado actualizado (200 OK) si todo sale ok
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(@PathVariable Long id,
                                                       @Valid
                                                       @RequestBody ProductoRequest request
                                                       ){
        ProductoResponse actualizado = productoService.actualizar(id, request);
        return ResponseEntity.ok().body(actualizado);
    }

    /**
     *  Método DELETE para desactivar algun producto (NO ES NECESARIO ELIMINARLO PARA DEJAR DE VISUALIZARLO)
     *  id = ID del producto a desactivar
     *  (No se necesita un response porque es un cambio de estado)
     *  Retorna sin contenido si todo sale bien
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id){
        productoService.desactivar(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Método GET para obtener los productos de bajo stock
     * Retorna la lista de productos con stock bajo
     */
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ProductoResponse>> listarStockBajo(){
        return ResponseEntity.ok().body(productoService.listarStockBajo());
    }

    /**
     * Método GET para listar los productos por vencer (los próximos 30 dias)
     * Retorna la lista de productos por vencer
     */
    @GetMapping("/por-vencer")
    public ResponseEntity<List<ProductoResponse>> listarPorVencer(
            @RequestParam(defaultValue = "30") int d){
        return ResponseEntity.ok().body(productoService.listarPorVencer(d));
    }
}