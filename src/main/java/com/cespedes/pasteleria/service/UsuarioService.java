package com.cespedes.pasteleria.service;

import com.cespedes.pasteleria.domain.Rol;
import com.cespedes.pasteleria.domain.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listarUsuarios();
    List<Rol> listarRoles();
    Usuario buscarUsuario(Integer idUsuario);
    void actualizarUsuario(Integer idUsuario, String nombre, String apellidos,
            boolean activo, List<Integer> idRoles);
    void eliminarUsuario(Integer idUsuario);
}
