package com.temucodulce.app_mvc.service;

import com.temucodulce.app_mvc.model.Usuario;
import com.temucodulce.app_mvc.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder; // Herramienta para encriptar

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Cuando alguien llene el formulario de registro
    public void registrarUsuario(Usuario usuario) {
        // 1. Encriptamos la contraseña que ingresó
        String claveEncriptada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(claveEncriptada);
        
        // 2. Le asignamos el rol de cliente normal
        usuario.setRol("CLIENT");
        
        // 3. Lo guardamos en PostgreSQL
        usuarioRepository.save(usuario);
    }
}