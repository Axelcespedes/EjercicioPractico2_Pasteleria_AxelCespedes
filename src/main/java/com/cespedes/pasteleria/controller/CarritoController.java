package com.cespedes.pasteleria.controller;

import com.cespedes.pasteleria.service.CarritoService;
import com.cespedes.pasteleria.service.PedidoService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CarritoController {

    private final CarritoService carritoService;
    private final PedidoService pedidoService;

    public CarritoController(CarritoService carritoService, PedidoService pedidoService) {
        this.carritoService = carritoService;
        this.pedidoService = pedidoService;
    }

    @GetMapping("/carrito")
    public String mostrarCarrito(Model model) {
        model.addAttribute("lineas", carritoService.obtenerLineas());
        model.addAttribute("resumen", carritoService.obtenerResumen());
        return "carrito/resumen";
    }

    @PostMapping("/carrito/agregar")
    public String agregar(@RequestParam Integer idPostre, RedirectAttributes atributos) {
        try {
            carritoService.agregarPostre(idPostre);
            atributos.addFlashAttribute("mensaje", "Postre agregado");
        } catch (IllegalStateException error) {
            atributos.addFlashAttribute("mensaje", error.getMessage());
        }
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/cambiar")
    public String cambiar(@RequestParam Integer idPostre, @RequestParam int cantidad,
            RedirectAttributes atributos) {
        try {
            carritoService.cambiarCantidad(idPostre, cantidad);
            atributos.addFlashAttribute("mensaje", "Cantidad actualizada");
        } catch (IllegalStateException error) {
            atributos.addFlashAttribute("mensaje", error.getMessage());
        }
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/quitar")
    public String quitar(@RequestParam Integer idPostre, RedirectAttributes atributos) {
        carritoService.quitarPostre(idPostre);
        atributos.addFlashAttribute("mensaje", "Postre eliminado del carrito");
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/confirmar")
    public String confirmar(Principal sesion, RedirectAttributes atributos) {
        try {
            Integer idPedido = pedidoService.confirmarPedido(sesion.getName(),
                    carritoService.obtenerCantidades());
            carritoService.vaciar();
            atributos.addFlashAttribute("mensaje", "Pedido registrado");
            return "redirect:/pedidos/mis-pedidos?idPedido=" + idPedido;
        } catch (IllegalStateException error) {
            atributos.addFlashAttribute("mensaje", error.getMessage());
            return "redirect:/carrito";
        }
    }

    @GetMapping("/pedidos/mis-pedidos")
    public String misPedidos(@RequestParam(required = false) Integer idPedido,
            Principal sesion, Model model) {
        model.addAttribute("pedidos", pedidoService.listarPropios(sesion.getName()));
        if (idPedido != null) {
            model.addAttribute("elegido", pedidoService.buscarPropio(idPedido, sesion.getName()));
        }
        return "carrito/pedidos";
    }
}
