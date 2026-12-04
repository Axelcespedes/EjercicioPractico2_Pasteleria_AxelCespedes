package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.ResumenCarrito;
import java.math.BigDecimal;

public interface CalculoService {
    ResumenCarrito calcularResumen(BigDecimal subtotal);
}
