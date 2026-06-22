package com.temucodulce.app_mvc.config;

import com.temucodulce.app_mvc.model.Producto;
import com.temucodulce.app_mvc.model.Usuario;
import com.temucodulce.app_mvc.repository.ProductoRepository;
import com.temucodulce.app_mvc.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UsuarioRepository usuarioRepository, ProductoRepository productoRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.findByEmail("admin@temucodulce.cl").isEmpty()) {
            Usuario admin = new Usuario();
            admin.setNombre("Jefe");
            admin.setApellido("Administrador");
            admin.setEmail("admin@temucodulce.cl");
            admin.setPassword(passwordEncoder.encode("admin123")); // Contraseña 
            admin.setRol("ADMIN");
            usuarioRepository.save(admin);
            System.out.println("✅ Usuario ADMIN creado con éxito.");
        }

        if (productoRepository.count() == 0) {
            productoRepository.save(new Producto("Torta Tres Leches", "Bizcocho húmedo con manjar y merengue", 15000));
            productoRepository.save(new Producto("Kuchen de Nuez", "Masa suave con relleno de nueces caramelizadas", 12000));
            productoRepository.save(new Producto("Brazo de Reina", "Clásico bizcocho enrollado con abundante manjar", 8500));
            System.out.println("✅ Productos de prueba creados con éxito.");
        }
    }
}