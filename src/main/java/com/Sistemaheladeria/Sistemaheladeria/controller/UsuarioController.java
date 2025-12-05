package com.Sistemaheladeria.Sistemaheladeria.controller; // Asegúrate del paquete correcto

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaProductos;
import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.service.ProductoServices;
import com.Sistemaheladeria.Sistemaheladeria.service.UsuarioServices;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsuarioController {
   
    @Autowired
    private ProductoServices productoServices;
    
    @Autowired
    private UsuarioServices usuarioServices;

    // ---------------------------------------------------------------------
    // 1. VISTA DEL CLIENTE (/productousuario) - MODIFICADO
    // ---------------------------------------------------------------------
    @GetMapping("/productousuario") 
    public String listarProductosUsuario(Model model) {
        
        // ✅ CAMBIO IMPORTANTE: 
        // Usamos listarActivos() en lugar de listar() para que los inactivos no aparezcan aquí.
        List<HeladeriaProductos> listaProductos = productoServices.listarActivos();
        
        model.addAttribute("listaProductos", listaProductos); 
        return "productousuario"; 
    }

    // ---------------------------------------------------------------------
    // 2. GESTIÓN DE USUARIOS (Administración)
    // ---------------------------------------------------------------------
    @GetMapping("/gestionusuario") 
    public String listarUsuariosAdmin(Model model) {
        List<HeladeriaUsuario> listaUsuarios = usuarioServices.listar();
        model.addAttribute("listaUsuarios", listaUsuarios); 
        return "GestionUsuario"; 
    }
    
    // ---------------------------------------------------------------------
    // 3. GUARDAR/ACTUALIZAR USUARIO
    // ---------------------------------------------------------------------
    @PostMapping("/gestionusuario/guardar")
    @Transactional
    public String guardarUsuario(@ModelAttribute HeladeriaUsuario usuario, RedirectAttributes redirectAttributes) {
        String mensaje;
        
        if (usuario.getId() != null && usuario.getId() != 0) {
            mensaje = "Usuario actualizado exitosamente.";
        } else {
            mensaje = "Usuario agregado exitosamente.";
        }
        
        usuarioServices.guardarOActualizar(usuario);
        
        redirectAttributes.addFlashAttribute("mensajeExito", "✅ " + mensaje);
        return "redirect:/gestionusuario";
    }
    
    // ---------------------------------------------------------------------
    // 4. ELIMINAR USUARIO
    // ---------------------------------------------------------------------
    @GetMapping("/gestionusuario/eliminar/{id}")
    @Transactional
    public String eliminarUsuario(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        
        HeladeriaUsuario usuario = new HeladeriaUsuario();
        usuario.setId(id);
        
        usuarioServices.eliminar(usuario); 
        
        redirectAttributes.addFlashAttribute("mensajeExito", "🗑 Usuario eliminado exitosamente.");
        
        return "redirect:/gestionusuario";
    }
}
