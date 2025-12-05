package com.Sistemaheladeria.Sistemaheladeria.controller; 

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPedido;
import com.Sistemaheladeria.Sistemaheladeria.service.HistorialService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/historial")
public class HistorialController {

    @Autowired
    private HistorialService historialService;

    // CLAVE: Usa la misma clave con la que guardas la Cédula/ID en la sesión (que debe ser String)
    private static final String ID_SESSION_KEY = "usuarioId"; 

    @GetMapping({"/", ""})
    public String verHistorial(HttpSession session, Model model) {
        
        // --- 1. Verificar Sesión y Obtener ID del Usuario (como String) ---
        Object usuarioIdObj = session.getAttribute(ID_SESSION_KEY); 

        if (usuarioIdObj == null) {
            return "redirect:/login"; 
        }

        String usuarioIdStr = usuarioIdObj.toString(); // Lo tratamos como String, como en tu Entity

        // --- 2. Obtener los Pedidos ---
        List<HeladeriaPedido> pedidos = historialService.obtenerPedidosPorUsuario(usuarioIdStr);
        
        // --- 3. Enviar a la Vista ---
        model.addAttribute("pedidos", pedidos); 
        
        return "Historial"; 
    }
}