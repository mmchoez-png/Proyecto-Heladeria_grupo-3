/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller.login;


import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.service.UsuarioService;
import com.Sistemaheladeria.Sistemaheladeria.service.login.LoginService;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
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

    // 1. Mapeo para MOSTRAR la página de login (GET)
    // Lo puedes dejar aquí o en el ViewController. Si lo pones aquí, quítalo del ViewController.
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Nombre de tu plantilla Thymeleaf (login.html)
    }

@PostMapping("/login")
@Transactional
public String processLogin(
        @RequestParam("correo") String correo,
        @RequestParam("contrasena") String contrasena,
        Model model,
        HttpSession session) {

   
    HeladeriaUsuario usuario = loginService.autenticarUsuario(correo, contrasena);

    if (usuario != null) {
        // **********************************************
        // * Autenticación Exitosa           *
        // **********************************************

        // 1. Guarda los datos clave en la Sesión (usando los nombres de Getters correctos)
        session.setAttribute("usuarioId", usuario.getId());
        // USANDO getNombre_completo() y getTipo_usuario() para coincidir con la Entidad
        session.setAttribute("usuarioNombre", usuario.getNombre_completo()); 
        session.setAttribute("usuarioTipo", usuario.getTipo_usuario());    

        // 2. Redirige según el tipo de usuario
        if ("administrador".equalsIgnoreCase(usuario.getTipo_usuario())) {
            return "redirect:/inicioadmin";
        } else if ("cliente".equalsIgnoreCase(usuario.getTipo_usuario())) {
            return "redirect:/usuario";
        } else {
            // Maneja otros tipos de usuario (si existen)
            return "redirect:/presentacion"; 
        }
    } else {
        // **********************************************
        // * Autenticación Fallida           *
        // **********************************************
        model.addAttribute("error", "Correo o contraseña incorrectos.");
        return "login"; // Vuelve a la página de login con el error
    }
}
}