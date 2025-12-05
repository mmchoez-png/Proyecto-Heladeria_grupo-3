package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPedido;
import com.Sistemaheladeria.Sistemaheladeria.service.PedidoService;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable; // Para eliminar por ID
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
// CAMBIO CLAVE: Usamos la URL de la vista para el mapeo base
@RequestMapping("/gestionpedido") 
public class PedidoController {
    
    @Autowired
    private PedidoService pedidoservice;
    
    
    // ---------------------------------------------------------------------
    // 1. MÉTODO GET: VISUALIZAR DATOS (READ)
    // ---------------------------------------------------------------------
    @GetMapping // Mapea a /gestionpedido
    public String listarPedidos(Model model) { 
        List<HeladeriaPedido> listaPedidos = pedidoservice.listar();
        model.addAttribute("listaPedidos", listaPedidos);
        return "gestionpedido"; 
    }

    // ---------------------------------------------------------------------
    // 2. MÉTODO POST: GUARDAR/ACTUALIZAR DATOS (CREATE & UPDATE)
    // ---------------------------------------------------------------------
    // Mapea a /gestionpedido/guardar
    // Este método maneja tanto INSERTAR (si ID es nulo) como ACTUALIZAR (si ID existe)
    @PostMapping("/guardar") 
    @Transactional
    public String guardarPedido(@ModelAttribute HeladeriaPedido pedido, RedirectAttributes redirectAttributes) { 
        
        String mensaje;
        if (pedido.getId() != null && pedido.getId() != 0) {
             // Si el ID existe, asumimos que es una actualización
             pedidoservice.actualizar(pedido);
             mensaje = "Pedido actualizado exitosamente.";
        } else {
             // Si el ID es nulo, asumimos que es una inserción
             pedidoservice.insertar(pedido);
             mensaje = "Pedido guardado exitosamente.";
        }
        
        redirectAttributes.addFlashAttribute("mensajeExito", "✅ " + mensaje);
        return "redirect:/gestionpedido";
    }
    
    // ---------------------------------------------------------------------
    // 3. MÉTODO GET: ELIMINAR PEDIDO (DELETE)
    // ---------------------------------------------------------------------
    // Usamos GET con PathVariable para facilitar el enlace desde Thymeleaf
    @GetMapping("/eliminar/{id}")
    @Transactional
    public String eliminarPedido(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        
        // Creamos una entidad mínima para usar tu método service.eliminar(pedido)
        HeladeriaPedido pedido = new HeladeriaPedido();
        pedido.setId(id);
        
        pedidoservice.eliminar(pedido); 
        
        redirectAttributes.addFlashAttribute("mensajeExito", "🗑 Pedido eliminado exitosamente.");
        
        return "redirect:/gestionpedido";
    }
}