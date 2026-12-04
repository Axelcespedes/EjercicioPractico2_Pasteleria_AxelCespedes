package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.CategoriaPostre;
import java.util.List;

public interface CategoriaPostreService {
    List<CategoriaPostre> listarCategorias();
    CategoriaPostre buscarCategoria(Integer idCategoria);
    void guardarCategoria(CategoriaPostre categoria);
    void eliminarCategoria(Integer idCategoria);
}
