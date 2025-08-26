package com.projectjava.demosclient.services.userService;

import com.projectjava.demosclient.dao.UserDao;
import com.projectjava.demosclient.dto.UsuarioDTO;
import com.projectjava.demosclient.entity.Rol;
import com.projectjava.demosclient.entity.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User; 
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserDao userDao;

    public UserServiceImpl(BCryptPasswordEncoder bCryptPasswordEncoder, UserDao userDao) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userDao = userDao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = userDao.findByEmail(username); // devuelve Usuario o null
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario inválido");
        }

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                getAuthorities(usuario.getListRoles())
        );
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Collection<Rol> roles) {
        if (roles == null) return Collections.emptyList();
        return roles.stream()
                .map(rol -> new SimpleGrantedAuthority(rol.getNombrerol()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Usuario> findAll() {
        return userDao.findAll();
    }

    @Override
    public void save(UsuarioDTO usuarioDTO) {
        Usuario usuario = new Usuario(
                usuarioDTO.getId(),
                usuarioDTO.getNombre(),
                usuarioDTO.getApellido(),
                usuarioDTO.getEmail(),
                bCryptPasswordEncoder.encode(usuarioDTO.getPassword()),
                usuarioDTO.getRoles()
        );
        userDao.save(usuario);
    }

    @Override
    public void editUser(Long id) {
        Usuario usuario = userDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        // actualizar campos si es necesario
        userDao.save(usuario);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userDao.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado");
        }
        userDao.deleteById(id);
    }
}
