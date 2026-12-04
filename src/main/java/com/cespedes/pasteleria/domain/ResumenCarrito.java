package com.cespedes.pasteleria.domain;

import java.math.BigDecimal;

public class ResumenCarrito {
    private final BigDecimal subtotal;
    private final BigDecimal impuesto;
    private final BigDecimal envio;

    public ResumenCarrito(BigDecimal subtotal, BigDecimal impuesto, BigDecimal envio) {
        this.subtotal = subtotal;
        this.impuesto = impuesto;
        this.envio = envio;
    }

    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getImpuesto() { return impuesto; }
    public BigDecimal getEnvio() { return envio; }
    public BigDecimal getTotal() { return subtotal.add(impuesto).add(envio); }
}
