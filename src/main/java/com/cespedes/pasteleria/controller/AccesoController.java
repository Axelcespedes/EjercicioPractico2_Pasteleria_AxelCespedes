package com.cespedes.pasteleria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AccesoController {

    @GetMapping("/login")
    public String mostrarIngreso() {
        return "acceso/login";
    }

    @RequestMapping("/acceso-denegado")
    public String mostrarDenegado() {
        return "acceso/denegado";
    }
}
