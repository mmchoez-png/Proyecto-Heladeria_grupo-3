package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.service.ComentarioNuevoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/comentario-nuevo") // Nueva URL base
public class ComentarioNuevoController {

    @Autowired
    private ComentarioNuevoService comentarioNuevoService;

    private static final String ID_SESSION_KEY = "usuarioId"; 

    // GET: Muestra la página de comentarios -> localhost:8083/comentario-nuevo
    @GetMapping({"/", ""})
    public String mostrarFormulario() {
        return "ComentarioNuevo"; 
    }
    
    // POST: Guarda el comentario -> localhost:8083/comentario-nuevo/guardar
    @PostMapping("/guardar")
    @ResponseBody 
    public String guardarComentario(
            @RequestParam("calificacion") String estrellas, 
            @RequestParam("opinion") String opinion, // Nombre del textarea en HTML
            HttpSession session) {

        Object usuarioIdObj = session.getAttribute(ID_SESSION_KEY);

        if (usuarioIdObj == null) {
            return "ERROR: Sesión expirada. Inicie sesión nuevamente.";
        }
        
        String usuarioId = usuarioIdObj.toString();
        
        try {
            comentarioNuevoService.guardarComentario(usuarioId, estrellas, opinion);
            return "SUCCESS";

        } catch (Exception e) {
            System.err.println("Error al guardar el nuevo comentario:");
            e.printStackTrace();
            return "ERROR: No se pudo guardar el comentario debido a un error interno.";
        }
    }
}
