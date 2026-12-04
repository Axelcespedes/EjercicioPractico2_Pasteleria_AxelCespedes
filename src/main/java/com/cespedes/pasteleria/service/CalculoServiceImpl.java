package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.ResumenCarrito;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CalculoServiceImpl implements CalculoService {

    @Value("${pasteleria.impuesto-porcentaje}")
    private BigDecimal porcentajeImpuesto;

    @Value("${pasteleria.costo-envio}")
    private BigDecimal costoEnvio;

    @Override
    public ResumenCarrito calcularResumen(BigDecimal subtotal) {
        BigDecimal impuesto = subtotal.multiply(porcentajeImpuesto)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal envio = subtotal.signum() > 0 ? costoEnvio : BigDecimal.ZERO;
        return new ResumenCarrito(subtotal, impuesto, envio);
    }
}
