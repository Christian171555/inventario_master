package com.projectjava.demosclient.services.userService;

import com.projectjava.demosclient.dto.UsuarioDTO;
import com.projectjava.demosclient.entity.Usuario;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

/**
 * Interfaz que define los métodos del servicio de usuario.
 * La implementación concreta se encuentra en UserServiceImpl.
 */
public interface UserService extends UserDetailsService {

    List<Usuario> findAll();

    void save(UsuarioDTO usuario);

    void editUser(Long id);

    void deleteUser(Long id);

    // Nota: loadUserByUsername(String username) ya está en UserDetailsService,
    // por lo que no es necesario volver a declararlo aquí.
}
