package com.temucodulce.app_mvc.controller;

import com.temucodulce.app_mvc.model.Usuario;
import com.temucodulce.app_mvc.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Mostrar la página de Login
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // buscará un archivo login.html
    }

    // Mostrar la página de Registro
    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        // Le pasamos un usuario vacío al formulario HTML para que lo llene
        model.addAttribute("usuario", new Usuario());
        return "register"; //buscará un archivo register.html
    }

    // Ruta que procesa los datos cuando el usuario hace clic en "Registrarse"
    @PostMapping("/register")
    public String procesarRegistro(@ModelAttribute("usuario") Usuario usuario) {
        usuarioService.registrarUsuario(usuario);
        // Si sale good, lo mandamos al login con un mensaje de exito
        return "redirect:/login?exito";
    }
}