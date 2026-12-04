package com.cespedes.pasteleria.repository;

import com.cespedes.pasteleria.domain.Pedido;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
    List<Pedido> findByUsuarioUsernameOrderByFechaDesc(String username);
    Optional<Pedido> findByIdPedidoAndUsuarioUsername(Integer idPedido, String username);
}
