package com.cespedes.pasteleria.repository;

import com.cespedes.pasteleria.domain.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByCorreo(String correo);
    Optional<Usuario> findByTokenActivacion(String tokenActivacion);
}
