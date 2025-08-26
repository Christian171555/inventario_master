package com.projectjava.demosclient.controllers;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.projectjava.demosclient.dto.UsuarioDTO;
import com.projectjava.demosclient.entity.Usuario;
import com.projectjava.demosclient.services.userService.UserService; // ✅ Import correcto

@Controller
@RequestMapping("")
public class LoginController {

    private final UserService userService; // ✅ Ahora con mayúscula

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                        Principal principal, Model model) {
        if (principal != null) {
            return "redirect:/";
        }
        if (error != null) {
            model.addAttribute("error", "Logeo incorrecto, usuario o contraseña");
        }
        return "/login";
    }

    @GetMapping("/registro")
    public String mostrarRegistroUsuario(Model model) {
        UsuarioDTO usuario = new UsuarioDTO();
        model.addAttribute("usuario", usuario);
        return "/registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute("usuario") UsuarioDTO usuario, Model model) {
        userService.save(usuario); // ✅ Ahora apunta al servicio correcto
        return "redirect:/login";
    }

    @GetMapping("/usuarios")
    public String mostrarUsuarios(Model modelos) {
        List<Usuario> usuarioList = userService.findAll();
        modelos.addAttribute("usuarios", usuarioList);
        return "/usuarios";
    }
}
