package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Postre;
import com.cespedes.pasteleria.repository.VentaPostre;
import java.math.BigDecimal;
import java.util.List;

public interface ConsultaService {
    List<Postre> consultarPorCategoria(Integer idCategoria);
    List<Postre> consultarPorPrecio(BigDecimal minimo, BigDecimal maximo);
    List<VentaPostre> consultarVentas(String texto);
}
