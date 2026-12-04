package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Pedido;
import java.util.List;
import java.util.Map;

public interface PedidoService {
    Integer confirmarPedido(String username, Map<Integer, Integer> cantidades);
    List<Pedido> listarPropios(String username);
    Pedido buscarPropio(Integer idPedido, String username);
}
