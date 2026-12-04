package com.cespedes.pasteleria.controller;

import com.cespedes.pasteleria.service.CategoriaPostreService;
import com.cespedes.pasteleria.service.ConsultaService;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;
    private final CategoriaPostreService categoriaService;

    public ConsultaController(ConsultaService consultaService, CategoriaPostreService categoriaService) {
        this.consultaService = consultaService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("/postres")
    public String consultarPostres(@RequestParam(required = false) Integer idCategoria,
            @RequestParam(required = false) BigDecimal minimo,
            @RequestParam(required = false) BigDecimal maximo, Model model) {
        model.addAttribute("categorias", categoriaService.listarCategorias());
        if (idCategoria != null) {
            model.addAttribute("porCategoria", consultaService.consultarPorCategoria(idCategoria));
        }
        if (minimo != null && maximo != null) {
            model.addAttribute("porPrecio", consultaService.consultarPorPrecio(minimo, maximo));
        }
        return "consultas/postres";
    }

    @GetMapping("/reporte")
    public String consultarReporte(@RequestParam(defaultValue = "") String texto, Model model) {
        model.addAttribute("ventas", consultaService.consultarVentas(texto));
        return "consultas/reporte";
    }
}