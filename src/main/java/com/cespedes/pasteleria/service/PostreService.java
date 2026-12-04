package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Postre;
import java.util.List;

public interface PostreService {
    List<Postre> listarPostres();
    Postre buscarPostre(Integer idPostre);
    void guardarPostre(Postre postre);
    void eliminarPostre(Integer idPostre);
}
