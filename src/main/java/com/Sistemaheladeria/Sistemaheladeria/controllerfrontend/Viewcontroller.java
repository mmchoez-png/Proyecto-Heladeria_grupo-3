package com.Sistemaheladeria.Sistemaheladeria.Controllerfrontend;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class Viewcontroller {
    
    

    private boolean isNotAdministrador(HttpSession session) {
        String tipoUsuario = (String) session.getAttribute("usuarioTipo");
        // Debe ser administrador
        return tipoUsuario == null || !"administrador".equalsIgnoreCase(tipoUsuario);
    }

    private boolean isNotCliente(HttpSession session) {
        String tipoUsuario = (String) session.getAttribute("usuarioTipo");

        return tipoUsuario == null || !"cliente".equalsIgnoreCase(tipoUsuario);
    }

    @GetMapping({"/", "/presentacion"})
    public String mostrarPresentacion() {
        return "Presentacion";
    }

  

    @GetMapping("/historia")
    public String mostrarHistoria() {
        return "Historia";
    }

    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro";
    }

    @GetMapping("/recuperar")
    public String mostrarrecuperar() {
        return "recuperar";
    }

    @GetMapping("/cambiar")
    public String mostrarcambiar() {

        return "cambiar";
    }

    @GetMapping("/inicioadmin")
    public String mostrarInicioadmin(HttpSession session) {
        if (isNotAdministrador(session)) {

            return "redirect:/login";
        }
        return "inicioadmin";
    }

   

  
   
      @GetMapping("/reportes")
    public String mostrarReportes(HttpSession session) {
        if (isNotAdministrador(session)) {
            return "redirect:/login";
        }
        return "reportes";
    }


  
    @GetMapping("/usuario")
    public String mostrarInicioUsuario(HttpSession session) {
        if (isNotCliente(session)) {
            return "redirect:/login";
        }
        return "iniciousuario";
    }

  



    @GetMapping("/soporte")
    public String mostrarSoporte(HttpSession session) {
        if (isNotCliente(session)) {
            return "redirect:/login";
        }
        return "soporte";
    }

 


   

}
   

