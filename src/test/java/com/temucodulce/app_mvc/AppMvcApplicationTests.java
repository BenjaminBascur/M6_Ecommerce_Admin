package com.temucodulce.app_mvc;

import com.temucodulce.app_mvc.model.Usuario;
import com.temucodulce.app_mvc.repository.UsuarioRepository;
import com.temucodulce.app_mvc.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional 
class AppMvcApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

 //Validar que el servicio de usuarios registra con rol CLIENT y encripta la clave
    @Test
    void testRegistrarUsuarioExitoso() {
        Usuario nuevo = new Usuario("Pedro", "Perez", "pedro@gmail.com", "clave123", null);
        
        usuarioService.registrarUsuario(nuevo);
        
        Optional<Usuario> guardado = usuarioRepository.findByEmail("pedro@gmail.com");
        assertTrue(guardado.isPresent());
        
        assertEquals("CLIENT", guardado.get().getRol()); 
        
        assertNotEquals("clave123", guardado.get().getPassword()); // Verifica que esté encriptada
    }

    //Validar que un usuario con rol CLIENT no puede entrar a la ruta de administración (Da error 403 Forbidden)
    @Test
    @WithMockUser(username = "cliente@gmail.com", roles = {"CLIENT"})
    void testAccesoRestringidoAdminParaCliente() throws Exception {
        mockMvc.perform(get("/admin/products"))
               .andExpect(status().isForbidden());
    }
}