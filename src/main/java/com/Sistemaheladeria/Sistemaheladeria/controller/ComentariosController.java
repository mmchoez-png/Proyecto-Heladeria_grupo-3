package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.service.ComentarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/comentarios")
public class ComentariosController {

    @Autowired
    private ComentarioService comentariosService; // El nombre del Service inyectado es correcto

    private static final String ID_SESSION_KEY = "usuarioId"; 

    // Mapeo para cargar la página (GET) -> localhost:8083/comentarios
    @GetMapping({"/", ""})
    public String mostrarComentarios() {
        return "Comentarios"; 
    }
    
    // Mapeo para guardar el comentario (POST) -> localhost:8083/comentarios/guardar
    @PostMapping("/guardar")
    @ResponseBody 
    public String guardarComentario(
            @RequestParam("calificacion") String estrellas, 
            @RequestParam("opinion") String opinion, 
            HttpSession session) {

        Object usuarioIdObj = session.getAttribute(ID_SESSION_KEY);

        if (usuarioIdObj == null) {
            return "ERROR: Sesión expirada. Inicie sesión nuevamente.";
        }
        
        String usuarioId = usuarioIdObj.toString();
        
        try {
            comentariosService.guardarComentario(usuarioId, estrellas, opinion);
            return "SUCCESS";

        } catch (Exception e) {
            // Imprime el error completo en la consola del servidor
            System.err.println("Error al guardar comentario:");
            e.printStackTrace(); 
            return "ERROR: No se pudo guardar el comentario debido a un error interno.";
        }
    }
}