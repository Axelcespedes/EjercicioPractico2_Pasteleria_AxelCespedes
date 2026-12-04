package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Rol;
import com.cespedes.pasteleria.domain.Usuario;
import com.cespedes.pasteleria.repository.RolRepository;
import com.cespedes.pasteleria.repository.UsuarioRepository;
import java.util.HashSet;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rol> listarRoles() {
        return rolRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario buscarUsuario(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario).orElseThrow();
    }

    @Override
    @Transactional
    public void actualizarUsuario(Integer idUsuario, String nombre, String apellidos,
            boolean activo, List<Integer> idRoles) {
        Usuario cuenta = usuarioRepository.findById(idUsuario).orElseThrow();
        cuenta.setNombre(nombre);
        cuenta.setApellidos(apellidos);
        cuenta.setActivo(activo);
        cuenta.setRoles(new HashSet<>(rolRepository.findAllById(idRoles)));
    }

    @Override
    @Transactional
    public void eliminarUsuario(Integer idUsuario) {
        usuarioRepository.deleteById(idUsuario);
    }
}