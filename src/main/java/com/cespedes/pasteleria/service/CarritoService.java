package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.LineaCarrito;
import com.cespedes.pasteleria.domain.ResumenCarrito;
import java.util.List;
import java.util.Map;

public interface CarritoService {
    void agregarPostre(Integer idPostre);
    void cambiarCantidad(Integer idPostre, int cantidad);
    void quitarPostre(Integer idPostre);
    List<LineaCarrito> obtenerLineas();
    ResumenCarrito obtenerResumen();
    Map<Integer, Integer> obtenerCantidades();
    void vaciar();
}