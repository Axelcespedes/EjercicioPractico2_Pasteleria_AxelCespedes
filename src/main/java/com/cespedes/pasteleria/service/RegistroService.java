package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Usuario;

public interface RegistroService {
    boolean registrarCliente(Usuario solicitud);
    boolean activarCuenta(String token);
}
