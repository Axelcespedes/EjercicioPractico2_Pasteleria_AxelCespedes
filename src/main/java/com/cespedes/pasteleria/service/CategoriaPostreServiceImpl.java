package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.CategoriaPostre;
import com.cespedes.pasteleria.repository.CategoriaPostreRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaPostreServiceImpl implements CategoriaPostreService {

    private final CategoriaPostreRepository categoriaRepository;

    public CategoriaPostreServiceImpl(CategoriaPostreRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaPostre> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaPostre buscarCategoria(Integer idCategoria) {
        return categoriaRepository.findById(idCategoria).orElseThrow();
    }

    @Override
    @Transactional
    public void guardarCategoria(CategoriaPostre categoria) {
        categoriaRepository.save(categoria);
    }

    @Override
    @Transactional
    public void eliminarCategoria(Integer idCategoria) {
        categoriaRepository.deleteById(idCategoria);
    }
}
