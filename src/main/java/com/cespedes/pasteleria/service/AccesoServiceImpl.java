package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Usuario;
import com.cespedes.pasteleria.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccesoServiceImpl implements AccesoService {

    private final UsuarioRepository usuarioRepository;

    public AccesoServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) {
        Usuario cuenta = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        String[] permisos = cuenta.getRoles().stream()
                .map(rol -> "ROLE_" + rol.getNombre())
                .toArray(String[]::new);
        return User.withUsername(cuenta.getUsername())
                .password(cuenta.getPassword())
                .disabled(!cuenta.isActivo())
                .authorities(permisos)
                .build();
    }
}
