package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.*;
import com.cespedes.pasteleria.repository.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PostreRepository postreRepository;
    private final UsuarioRepository usuarioRepository;
    private final CalculoService calculoService;

    public PedidoServiceImpl(PedidoRepository pedidoRepository, PostreRepository postreRepository,
            UsuarioRepository usuarioRepository, CalculoService calculoService) {
        this.pedidoRepository = pedidoRepository;
        this.postreRepository = postreRepository;
        this.usuarioRepository = usuarioRepository;
        this.calculoService = calculoService;
    }

    @Override
    @Transactional
    public Integer confirmarPedido(String username, Map<Integer, Integer> cantidades) {
        if (cantidades.isEmpty()) {
            throw new IllegalStateException("El carrito está vacío");
        }
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuarioRepository.findByUsername(username).orElseThrow());
        pedido.setFecha(LocalDateTime.now());
        BigDecimal subtotal = BigDecimal.ZERO;

        for (Map.Entry<Integer, Integer> item : cantidades.entrySet()) {
            Postre postre = postreRepository.findById(item.getKey()).orElseThrow();
            int cantidad = item.getValue();
            if (!postre.isActivo() || cantidad > postre.getExistencias()) {
                throw new IllegalStateException("No hay existencias de " + postre.getNombre());
            }
            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setPostre(postre);
            detalle.setCantidad(cantidad);
            detalle.setPrecioHistorico(postre.getPrecio());
            pedido.getDetalles().add(detalle);
            postre.setExistencias(postre.getExistencias() - cantidad);
            subtotal = subtotal.add(postre.getPrecio().multiply(BigDecimal.valueOf(cantidad)));
        }

        ResumenCarrito resumen = calculoService.calcularResumen(subtotal);
        pedido.setSubtotal(resumen.getSubtotal());
        pedido.setImpuesto(resumen.getImpuesto());
        pedido.setEnvio(resumen.getEnvio());
        pedido.setTotal(resumen.getTotal());
        return pedidoRepository.save(pedido).getIdPedido();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pedido> listarPropios(String username) {
        return pedidoRepository.findByUsuarioUsernameOrderByFechaDesc(username);
    }

    @Override
    @Transactional(readOnly = true)
    public Pedido buscarPropio(Integer idPedido, String username) {
        return pedidoRepository.findByIdPedidoAndUsuarioUsername(idPedido, username).orElseThrow();
    }
}