package com.Sistemaheladeria.Sistemaheladeria.controller.front;



import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogoutController {

    /**
     * Maneja la solicitud GET /logout.
     * Invalida la sesión del usuario y redirige a la página de inicio de sesión.
     */
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        
        // 1. Verificar si la sesión existe y es válida
        if (session != null) {
            // 2. Eliminar todos los atributos de la sesión (usuarioId, usuarioTipo, etc.)
            session.invalidate();
        }
        
        // 3. Redirigir al usuario a la página de inicio de sesión
        return "redirect:/login"; 
    }
}