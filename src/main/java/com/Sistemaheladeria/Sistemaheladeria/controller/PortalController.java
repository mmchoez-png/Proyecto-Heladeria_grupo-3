package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.service.PortalService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/portal") // Mapea la URL base a /portal
public class PortalController {

    @Autowired
    private PortalService portalService;

    // Clave de sesión
    private static final String ID_SESSION_KEY = "usuarioId"; 

    // GET: Muestra la página del formulario -> localhost:8083/portal
    @GetMapping({"/", ""})
    public String mostrarFormulario() {
        // Asumo que tu plantilla HTML se llama Portal.html
        return "Portal"; 
    }
    
    // POST: Recibe y guarda la consulta -> localhost:8083/portal/enviar
    @PostMapping("/enviar")
    @ResponseBody 
    public String enviarConsulta(
            @RequestParam("asunto") String asunto, 
            @RequestParam("mensaje") String mensaje, 
            HttpSession session) {

        Object usuarioIdObj = session.getAttribute(ID_SESSION_KEY);

        if (usuarioIdObj == null) {
            return "ERROR: Sesión expirada. Inicie sesión nuevamente.";
        }
        
        String usuarioId = usuarioIdObj.toString();
        
        try {
            portalService.enviarConsulta(usuarioId, asunto, mensaje);
            return "SUCCESS";

        } catch (Exception e) {
            System.err.println("Error al enviar consulta del portal: " + e.getMessage());
            e.printStackTrace();
            return "ERROR: No se pudo enviar la consulta debido a un error interno.";
        }
    }
}