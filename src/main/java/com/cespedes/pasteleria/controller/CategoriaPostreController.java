package com.cespedes.pasteleria.controller;

import com.cespedes.pasteleria.domain.CategoriaPostre;
import com.cespedes.pasteleria.service.CategoriaPostreService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaPostreController {

    private final CategoriaPostreService categoriaService;

    public CategoriaPostreController(CategoriaPostreService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/")
    public String mostrarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.listarCategorias());
        model.addAttribute("categoriaPostre", new CategoriaPostre());
        return "categorias/gestion";
    }

    @GetMapping("/editar/{idCategoria}")
    public String editarCategoria(@PathVariable Integer idCategoria, Model model) {
        model.addAttribute("categorias", categoriaService.listarCategorias());
        model.addAttribute("categoriaPostre", categoriaService.buscarCategoria(idCategoria));
        return "categorias/gestion";
    }

    @PostMapping("/guardar")
    public String guardarCategoria(@Valid CategoriaPostre categoriaPostre,
            BindingResult resultado, RedirectAttributes atributos) {
        if (resultado.hasErrors()) {
            atributos.addFlashAttribute("mensaje", "Revise los datos de la categoría");
        } else {
            categoriaService.guardarCategoria(categoriaPostre);
            atributos.addFlashAttribute("mensaje", "Categoría guardada");
        }
        return "redirect:/categorias/";
    }

    @PostMapping("/eliminar")
    public String eliminarCategoria(@RequestParam Integer idCategoria, RedirectAttributes atributos) {
        try {
            categoriaService.eliminarCategoria(idCategoria);
            atributos.addFlashAttribute("mensaje", "Categoría eliminada");
        } catch (org.springframework.dao.DataIntegrityViolationException error) {
            atributos.addFlashAttribute("mensaje", "No se puede eliminar: tiene postres asociados");
        }
        return "redirect:/categorias/";
    }
}