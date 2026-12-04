package com.cespedes.pasteleria.controller;

import com.cespedes.pasteleria.service.UsuarioService;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/")
    public String mostrarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        return "usuarios/gestion";
    }

    @GetMapping("/editar/{idUsuario}")
    public String editarUsuario(@PathVariable Integer idUsuario, Model model) {
        model.addAttribute("seleccionado", usuarioService.buscarUsuario(idUsuario));
        model.addAttribute("roles", usuarioService.listarRoles());
        return mostrarUsuarios(model);
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@RequestParam Integer idUsuario, @RequestParam String nombre,
            @RequestParam String apellidos, @RequestParam(defaultValue = "false") boolean activo,
            @RequestParam(required = false) List<Integer> idRoles, RedirectAttributes atributos) {
        if (nombre.isBlank() || apellidos.isBlank() || idRoles == null) {
            atributos.addFlashAttribute("mensaje", "Complete los datos y elija al menos un rol");
        } else {
            usuarioService.actualizarUsuario(idUsuario, nombre, apellidos, activo, idRoles);
            atributos.addFlashAttribute("mensaje", "Usuario actualizado");
        }
        return "redirect:/usuarios/";
    }

    @PostMapping("/eliminar")
    public String eliminarUsuario(@RequestParam Integer idUsuario, RedirectAttributes atributos) {
        try {
            usuarioService.eliminarUsuario(idUsuario);
            atributos.addFlashAttribute("mensaje", "Usuario eliminado");
        } catch (DataIntegrityViolationException error) {
            atributos.addFlashAttribute("mensaje", "No se puede eliminar: tiene pedidos");
        }
        return "redirect:/usuarios/";
    }
}
