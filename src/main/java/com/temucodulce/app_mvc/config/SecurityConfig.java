package com.temucodulce.app_mvc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Rutas públicas: cualquiera puede ver el login, el registro y los archivos de diseño
                .requestMatchers("/login", "/register", "/css/**", "/js/**", "/img/**").permitAll()
                
                // Rutas protegidas por Rol: Solo el ADMIN puede entrar a administrar productos
                .requestMatchers("/admin/**").hasRole("ADMIN")
                
                // Cualquier otra ruta (como el catálogo del cliente) requiere estar autenticado
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login") // Decir a Spring que usaremos el HTML para el login
                .successHandler(customSuccessHandler()) // Redirección inteligente tras un login
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout") // Al salir, lo mandamos al login con un mensaje
                .permitAll()
            );

        return http.build();
    }

    // Encriptador de contraseñas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Este es el manejador que cumple tu requisito del MVP: Redirigir según el rol
    @Bean
    public AuthenticationSuccessHandler customSuccessHandler() {
        return (request, response, authentication) -> {
            
            // Verificacion si el usuario que acaba de entrar tiene el rol "ROLE_ADMIN"
            boolean isAdmin = authentication.getAuthorities().stream()
                    .anyMatch(rol -> rol.getAuthority().equals("ROLE_ADMIN"));
            
            if (isAdmin) {
                // Si es el admi, lo mandamos directo a su panel
                response.sendRedirect("/admin/products");
            } else {
                // Si es un CLIENT, lo mandamos a ver los pasteles
                response.sendRedirect("/catalogo");
            }
        };
    }
}