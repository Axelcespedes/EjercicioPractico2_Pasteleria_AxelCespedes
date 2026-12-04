package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Usuario;
import com.cespedes.pasteleria.repository.RolRepository;
import com.cespedes.pasteleria.repository.UsuarioRepository;
import java.util.UUID;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistroServiceImpl implements RegistroService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder codificador;
    private final JavaMailSender enviadorCorreo;

    public RegistroServiceImpl(UsuarioRepository usuarioRepository, RolRepository rolRepository,
            PasswordEncoder codificador, JavaMailSender enviadorCorreo) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.codificador = codificador;
        this.enviadorCorreo = enviadorCorreo;
    }

    @Override
    @Transactional
    public boolean registrarCliente(Usuario solicitud) {
        if (usuarioRepository.existsByUsername(solicitud.getUsername())
                || usuarioRepository.existsByCorreo(solicitud.getCorreo())) {
            return false;
        }
        Usuario cliente = new Usuario();
        cliente.setUsername(solicitud.getUsername());
        cliente.setPassword(codificador.encode(solicitud.getPassword()));
        cliente.setNombre(solicitud.getNombre());
        cliente.setApellidos(solicitud.getApellidos());
        cliente.setCorreo(solicitud.getCorreo());
        cliente.setActivo(false);
        cliente.setTokenActivacion(UUID.randomUUID().toString());
        cliente.getRoles().add(rolRepository.findByNombre("CLIENTE").orElseThrow());
        usuarioRepository.save(cliente);
        enviarActivacion(cliente);
        return true;
    }

    private void enviarActivacion(Usuario cliente) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setFrom("no-responder@dulceantojo.test");
        mensaje.setTo(cliente.getCorreo());
        mensaje.setSubject("Active su cuenta de Dulce Antojo");
        mensaje.setText("Abra este enlace para activar su cuenta:\n"
                + "http://localhost:8087/registro/activar?token=" + cliente.getTokenActivacion());
        enviadorCorreo.send(mensaje);
    }

    @Override
    @Transactional
    public boolean activarCuenta(String token) {
        return usuarioRepository.findByTokenActivacion(token).map(cuenta -> {
            cuenta.setActivo(true);
            cuenta.setTokenActivacion(null);
            return true;
        }).orElse(false);
    }
}
