package com.cespedes.pasteleria.controller;

import com.cespedes.pasteleria.domain.Usuario;
import com.cespedes.pasteleria.service.RegistroService;
import jakarta.validation.Valid;
import org.springframework.mail.MailException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    private final RegistroService registroService;

    public RegistroController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @GetMapping
    public String mostrarRegistro(Model model) {
        model.addAttribute("solicitud", new Usuario());
        return "acceso/registro";
    }

    @PostMapping
    public String procesarRegistro(@Valid @ModelAttribute("solicitud") Usuario solicitud,
            BindingResult resultado, Model model, RedirectAttributes atributos) {
        if (resultado.hasErrors()) {
            return "acceso/registro";
        }
        try {
            if (!registroService.registrarCliente(solicitud)) {
                model.addAttribute("aviso", "El usuario o el correo ya existe");
                return "acceso/registro";
            }
         } catch (MailException error) {
            error.printStackTrace();
            model.addAttribute("aviso", "No se pudo enviar el correo, intente de nuevo");
            return "acceso/registro";
        }
        atributos.addFlashAttribute("mensaje", "Revise su correo para activar la cuenta");
        return "redirect:/registro";
    }

    @GetMapping("/activar")
    public String activar(@RequestParam String token, RedirectAttributes atributos) {
        atributos.addFlashAttribute("mensaje", registroService.activarCuenta(token)
                ? "Cuenta activada, ya puede iniciar sesión" : "Enlace no válido");
        return "redirect:/registro";
    }
}
