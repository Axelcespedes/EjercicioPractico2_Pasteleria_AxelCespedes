package com.cespedes.pasteleria.repository;

import java.math.BigDecimal;

public interface VentaPostre {
    String getNombre();
    Long getUnidades();
    BigDecimal getMonto();
}