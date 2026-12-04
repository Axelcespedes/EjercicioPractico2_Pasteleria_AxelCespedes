package com.cespedes.pasteleria.domain;

import java.math.BigDecimal;

public class LineaCarrito {
    private final Postre postre;
    private final int cantidad;

    public LineaCarrito(Postre postre, int cantidad) {
        this.postre = postre;
        this.cantidad = cantidad;
    }

    public Postre getPostre() { return postre; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getImporte() {
        return postre.getPrecio().multiply(BigDecimal.valueOf(cantidad));
    }
}
