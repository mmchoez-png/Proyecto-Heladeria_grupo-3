package com.Sistemaheladeria.Sistemaheladeria.controller.front;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.service.PerfilService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/perfil")
public class PerfilController {
    
    @Autowired
    private PerfilService perfilService; 

    private static final String ID_SESSION_KEY = "usuarioId"; 

    // Mapeo GET (Cargar Perfil)
    @GetMapping({"/", ""}) 
    public String mostrarFormularioEdicion(HttpSession session, Model model) {
        
        Object cedulaObj = session.getAttribute(ID_SESSION_KEY); 

        if (cedulaObj == null) {
            return "redirect:/login"; 
        }

        String cedula;
        try {
            // Conversión de sesión corregida (siempre usamos String para la cédula)
            cedula = cedulaObj.toString(); 
        } catch (Exception e) {
            session.invalidate(); 
            return "redirect:/login"; 
        }

        try {
            HeladeriaUsuario usuario = perfilService.obtenerPerfil(cedula); 
            model.addAttribute("usuario", usuario);
            
        } catch (RuntimeException e) {
            session.invalidate(); 
            return "redirect:/login"; 
        }

        return "Perfil"; 
    }

   @PostMapping("/actualizar")
    @ResponseBody // <--- CLAVE para devolver texto simple y no una plantilla
    public String actualizarPerfil(
            @RequestParam("cedula") String cedula,
            @RequestParam("nombre") String nombre,
            @RequestParam("correo") String correo,
            @RequestParam(value = "contrasena", required = false) String contrasena) {

        try {
            perfilService.actualizarDatos(cedula, nombre, correo, contrasena);
            return "SUCCESS"; // Mensaje de éxito

        } catch (Exception e) {
            return "ERROR: " + e.getMessage(); // Mensaje de error
        }
    }
}