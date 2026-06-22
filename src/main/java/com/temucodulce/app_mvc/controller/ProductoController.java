package com.temucodulce.app_mvc.controller;

import com.temucodulce.app_mvc.model.Producto;
import com.temucodulce.app_mvc.repository.ProductoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // ==========================================
    // VISTA DEL CLIENTE
    // ==========================================
    @GetMapping("/catalogo")
    public String verCatalogo(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "catalogo";
    }

    // ==========================================
    // VISTAS DEL ADMINISTRADOR (CRUD)
    // ==========================================
    
    // 1. Listar productos en el panel de administración
    @GetMapping("/admin/products")
    public String listarProductosAdmin(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "admin-productos"; // Buscará admin-productos.html
    }

    // 2. Mostrar formulario para crear un producto nuevo
    @GetMapping("/admin/products/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "form-producto"; // Buscará el form-producto.html
    }

    // 3. Procesar el guardado (crear el nuevo o actualizar existente)
    @PostMapping("/admin/products/guardar")
    public String guardarProducto(@ModelAttribute("producto") Producto producto) {
        productoRepository.save(producto);
        return "redirect:/admin/products?exito";
    }

    // 4. Mostrar formulario para editar un producto existente
    @GetMapping("/admin/products/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID de producto inválido: " + id));
        model.addAttribute("producto", producto);
        return "form-producto"; // Reutiliza el mismisisimo formularito
    }

    // 5. Eliminar un producto de la base de datos
    @GetMapping("/admin/products/eliminar/{id}")
    public String eliminarProducto(@PathVariable("id") Long id) {
        productoRepository.deleteById(id);
        return "redirect:/admin/products?eliminado";
    }
}