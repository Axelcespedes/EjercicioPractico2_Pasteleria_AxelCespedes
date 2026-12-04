package com.cespedes.pasteleria.controller;

import com.cespedes.pasteleria.domain.Postre;
import com.cespedes.pasteleria.service.CategoriaPostreService;
import com.cespedes.pasteleria.service.PostreService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/postres")
public class PostreController {

    private final PostreService postreService;
    private final CategoriaPostreService categoriaService;

    public PostreController(PostreService postreService, CategoriaPostreService categoriaService) {
        this.postreService = postreService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("/")
    public String mostrarPostres(Model model) {
        return prepararGestion(model, new Postre());
    }

    @GetMapping("/editar/{idPostre}")
    public String editarPostre(@PathVariable Integer idPostre, Model model) {
        return prepararGestion(model, postreService.buscarPostre(idPostre));
    }

    private String prepararGestion(Model model, Postre postre) {
        model.addAttribute("postre", postre);
        model.addAttribute("postres", postreService.listarPostres());
        model.addAttribute("categorias", categoriaService.listarCategorias());
        return "postres/gestion";
    }

    @PostMapping("/guardar")
    public String guardarPostre(@Valid Postre postre, BindingResult resultado,
            RedirectAttributes atributos) {
        if (resultado.hasErrors()) {
            atributos.addFlashAttribute("mensaje", "Revise los datos del postre");
        } else {
            postreService.guardarPostre(postre);
            atributos.addFlashAttribute("mensaje", "Postre guardado");
        }
        return "redirect:/postres/";
    }

     @GetMapping("/catalogo")
    public String mostrarCatalogo(Model model) {
        model.addAttribute("postres", postreService.listarPostres().stream()
                .filter(Postre::isActivo).toList());
        return "postres/catalogo";
    }

    @PostMapping("/eliminar")
    public String eliminarPostre(@RequestParam Integer idPostre, RedirectAttributes atributos) {
        try {
            postreService.eliminarPostre(idPostre);
            atributos.addFlashAttribute("mensaje", "Postre eliminado");
        } catch (DataIntegrityViolationException error) {
            atributos.addFlashAttribute("mensaje", "No se puede eliminar: tiene pedidos asociados");
        }
        return "redirect:/postres/";
    }
}
