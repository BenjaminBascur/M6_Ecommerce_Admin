package com.temucodulce.app_mvc.repository;

import com.temucodulce.app_mvc.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Spring Boot lee el nombre del método y automáticamente crea una consulta SQL equivalente a "SELECT * FROM usuarios WHERE email = ?"
    Optional<Usuario> findByEmail(String email);
}