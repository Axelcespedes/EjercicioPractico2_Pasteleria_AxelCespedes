package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.LineaCarrito;
import com.cespedes.pasteleria.domain.Postre;
import com.cespedes.pasteleria.domain.ResumenCarrito;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

@Service
@SessionScope
public class CarritoServiceImpl implements CarritoService {

    private final Map<Integer, Integer> cantidades = new LinkedHashMap<>();
    private final PostreService postreService;
    private final CalculoService calculoService;

    public CarritoServiceImpl(PostreService postreService, CalculoService calculoService) {
        this.postreService = postreService;
        this.calculoService = calculoService;
    }

    @Override
    public void agregarPostre(Integer idPostre) {
        cambiarCantidad(idPostre, cantidades.getOrDefault(idPostre, 0) + 1);
    }

    @Override
    public void cambiarCantidad(Integer idPostre, int cantidad) {
        Postre postre = postreService.buscarPostre(idPostre);
        if (!postre.isActivo() || cantidad < 1 || cantidad > postre.getExistencias()) {
            throw new IllegalStateException("Cantidad no disponible de " + postre.getNombre());
        }
        cantidades.put(idPostre, cantidad);
    }

    @Override
    public void quitarPostre(Integer idPostre) {
        cantidades.remove(idPostre);
    }

    @Override
    public List<LineaCarrito> obtenerLineas() {
        return cantidades.entrySet().stream()
                .map(item -> new LineaCarrito(postreService.buscarPostre(item.getKey()), item.getValue()))
                .toList();
    }

    @Override
    public ResumenCarrito obtenerResumen() {
        BigDecimal subtotal = obtenerLineas().stream()
                .map(LineaCarrito::getImporte)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return calculoService.calcularResumen(subtotal);
    }

    @Override
    public Map<Integer, Integer> obtenerCantidades() {
        return new LinkedHashMap<>(cantidades);
    }

    @Override
    public void vaciar() {
        cantidades.clear();
    }
}
