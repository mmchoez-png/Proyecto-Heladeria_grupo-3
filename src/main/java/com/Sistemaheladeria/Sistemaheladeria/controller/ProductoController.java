package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaProductos;
import com.Sistemaheladeria.Sistemaheladeria.service.ProductoServices;
import jakarta.transaction.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProductoController {

    @Autowired
    private ProductoServices productoservice;

    // Asegúrate de que esta ruta sea la correcta en tu PC
    private static final String RUTA_BASE_IMAGENES = "C:/Users/Home/Desktopheladeria/heladeria-uploads-final/"; 


    // ---------------------------------------------------------------------
    // 1. VISUALIZAR DATOS EN LA PÁGINA PÚBLICA (/productos)
    // ---------------------------------------------------------------------
    @GetMapping("/productos")
    public String listarProductosPublicos(Model model) {
        // ✅ CAMBIO REALIZADO: Usamos listarActivos() para ocultar los inactivos al público
        List<HeladeriaProductos> listaProductos = productoservice.listarActivos();
        
        model.addAttribute("listaProductos", listaProductos);
        return "productos";
    }

    // ---------------------------------------------------------------------
    // 2. VISUALIZAR DATOS DE ADMINISTRACIÓN (/gestionproducto)
    // ---------------------------------------------------------------------
    @GetMapping("/gestionproducto")
    public String listarProductosAdmin(Model model) {
        // AQUÍ SE MANTIENE listar() PORQUE EL ADMIN DEBE VER TODO (ACTIVOS E INACTIVOS)
        List<HeladeriaProductos> listaProductos = productoservice.listar();
        
        model.addAttribute("listaProductos", listaProductos);
        return "GestionProducto"; 
    }

    // ---------------------------------------------------------------------
    // 3. FORMULARIO PARA CREAR NUEVO PRODUCTO
    // ---------------------------------------------------------------------
    @GetMapping("/gestionproducto/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("producto", new HeladeriaProductos());
        return "FormularioProducto";
    }

    // ---------------------------------------------------------------------
    // 4. GUARDAR/ACTUALIZAR DATOS 
    // ---------------------------------------------------------------------
    @PostMapping("/gestionproducto/guardar")
    @Transactional
    public String guardarProducto(
            @ModelAttribute HeladeriaProductos producto,
            @RequestParam(name = "file", required = false) MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {
        String mensaje = "Producto guardado/actualizado exitosamente.";

        try {
            boolean isFilePresent = (file != null && !file.isEmpty());

            // ------------------- 1. MANEJO DE IMAGEN Y ARCHIVO -------------------

            if (isFilePresent) {
                // A. Se sube un nuevo archivo
                String nombreArchivo = file.getOriginalFilename();
                producto.setImagen(nombreArchivo); 

                Path rutaDirectorio = Paths.get(RUTA_BASE_IMAGENES);
                Path rutaArchivo = rutaDirectorio.resolve(nombreArchivo);

                // Crea la carpeta si no existe
                if (!Files.exists(rutaDirectorio)) {
                    Files.createDirectories(rutaDirectorio);
                }

                Files.copy(file.getInputStream(), rutaArchivo, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                mensaje = (producto.getId() != null && producto.getId() != 0) ? "Producto actualizado con nueva imagen." : "Producto guardado exitosamente.";

            } else if (producto.getId() != null && producto.getId() != 0) {
                // B. Edición SIN nuevo archivo: Mantener imagen anterior
                Optional<HeladeriaProductos> productoExistente = productoservice.buscarPorId(producto.getId());

                if (productoExistente.isPresent()) {
                    producto.setImagen(productoExistente.get().getImagen());
                } else {
                    producto.setImagen("placeholder.jpg"); 
                }
                mensaje = "Producto actualizado (imagen mantenida).";
            } else {
                // C. Producto nuevo sin subir imagen: Usar placeholder
                producto.setImagen("placeholder.jpg"); 
                mensaje = "Producto guardado exitosamente (sin imagen subida).";
            }

            // ------------------- 2. LÓGICA DE BASE DE DATOS -------------------
            // El objeto 'producto' ya trae el campo 'estado' desde el formulario HTML
            productoservice.actualizar(producto);
            
            redirectAttributes.addFlashAttribute("mensajeExito", "✅ " + mensaje);

        } catch (IOException e) {
            System.err.println("❌ ERROR (IO/FILESYSTEM) al guardar el archivo: " + e.getMessage()); 
            redirectAttributes.addFlashAttribute("mensajeError", "❌ Error de servidor al guardar el archivo. Revise permisos: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ ERROR FATAL al guardar el producto: " + e.getMessage()); 
            e.printStackTrace(); 
            redirectAttributes.addFlashAttribute("mensajeError", "❌ Error de aplicación al guardar los datos.");
        }

        return "redirect:/gestionproducto";
    }

    // ---------------------------------------------------------------------
    // 5. CARGAR PRODUCTO PARA MODIFICACIÓN
    // ---------------------------------------------------------------------
    @GetMapping("/gestionproducto/modificar/{id}")
    public String mostrarFormularioModificar(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Optional<HeladeriaProductos> optionalProducto = productoservice.buscarPorId(id);
            if (optionalProducto.isEmpty()) {
                redirectAttributes.addFlashAttribute("mensajeError", "❌ Producto no encontrado con ID: " + id);
                return "redirect:/gestionproducto";
            }
            HeladeriaProductos producto = optionalProducto.get();
            model.addAttribute("producto", producto);
            return "FormularioProducto"; // Ojo: Asegúrate de que este HTML exista o redirige al modal si usas modal
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "❌ Error al cargar el producto para edición. " + e.getMessage());
            return "redirect:/gestionproducto";
        }
    }

    // ---------------------------------------------------------------------
    // 6. ELIMINAR PRODUCTO
    // ---------------------------------------------------------------------
    @GetMapping("/gestionproducto/eliminar/{id}")
    @Transactional
    public String eliminarProducto(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        HeladeriaProductos producto = new HeladeriaProductos();
        producto.setId(id);
        productoservice.eliminar(producto);
        redirectAttributes.addFlashAttribute("mensajeExito", "🗑 Producto eliminado exitosamente.");
        return "redirect:/gestionproducto";
    }
}