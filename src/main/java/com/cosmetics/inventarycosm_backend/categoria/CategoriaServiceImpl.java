package com.cosmetics.inventarycosm_backend.categoria;

import com.cosmetics.inventarycosm_backend.categoria.dto.CategoriaRequest;
import com.cosmetics.inventarycosm_backend.categoria.dto.CategoriaResponse;
import com.cosmetics.inventarycosm_backend.common.exception.ConflictoNegocioException;
import com.cosmetics.inventarycosm_backend.common.exception.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaResponse::from)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponse obtenerPorId(Long id) {
        return CategoriaResponse.from(buscarOExcepcion(id));
    }

    @Override
    @Transactional
    public CategoriaResponse crear(CategoriaRequest request) {
        if (categoriaRepository.existsByNombre(request.nombre())) {
            throw new ConflictoNegocioException("Ya existe una categoría llamada " + request.nombre());
        }

        Categoria categoria = new Categoria(request.nombre(), request.descripcion());
        return CategoriaResponse.from(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional
    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {
        Categoria categoria = buscarOExcepcion(id);

        boolean cambioNombre = !categoria.getNombre().equals(request.nombre());
        if (cambioNombre && categoriaRepository.existsByNombre(request.nombre())) {
            throw new ConflictoNegocioException("Ya existe una categoría llamada " + request.nombre());
        }

        categoria.actualizar(request.nombre(), request.descripcion());
        return CategoriaResponse.from(categoria);
    }

    private Categoria buscarOExcepcion(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la categoría con id " + id));
    }
}