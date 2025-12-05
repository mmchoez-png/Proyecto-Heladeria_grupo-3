
package com.Sistemaheladeria.Sistemaheladeria.controller.front;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.service.login.LoginService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    
    @Autowired
    private LoginService loginService;

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(
            @RequestParam("correo") String correo,
            @RequestParam("contrasena") String contrasena,
            Model model,
            HttpSession session) {

        // Nota: Asumo que loginService.autenticarUsuario() devuelve HeladeriaUsuario o null
        HeladeriaUsuario usuario = loginService.autenticarUsuario(correo, contrasena);

        if (usuario != null) {
            
            // **********************************************
            // * CORRECCIÓN CLAVE: Guardar la CÉDULA (String) *
            // **********************************************
            session.setAttribute("usuarioId", usuario.getCedula()); 
            
            session.setAttribute("usuarioNombre", usuario.getNombre_completo()); 
            session.setAttribute("usuarioTipo", usuario.getTipo_usuario());    

            if ("administrador".equalsIgnoreCase(usuario.getTipo_usuario())) {
                return "redirect:/inicioadmin";
            } else if ("cliente".equalsIgnoreCase(usuario.getTipo_usuario())) {
                return "redirect:/usuario";
            } else {
                return "redirect:/presentacion"; 
            }
        } else {
           
            model.addAttribute("error", "Correo o contraseña incorrectos.");
            return "login";
        }
    }
}