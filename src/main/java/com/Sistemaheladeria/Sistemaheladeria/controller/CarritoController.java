package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaCarrito;
import com.Sistemaheladeria.Sistemaheladeria.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    // --- ID FIJO: Reemplaza con lógica de autenticación/sesión real ---
    private final String USUARIO_ACTUAL_ID = "1"; 
    
    // --------------------------------------------------------------------------
    // ✅ FUNCIÓN DE AGREGAR PRODUCTOS (POST) - SUMA EL SUBTOTAL
    // --------------------------------------------------------------------------
    
    @PostMapping("/agregar") // Mapeo consistente con tu HTML: /carrito/agregar
    public String agregarAlCarrito(
        @ModelAttribute HeladeriaCarrito item,
        @RequestParam("productoId") String productoId, 
        @RequestParam("toppingId") String toppingId,
        @RequestParam("cantidad") String cantidadStr, 
        RedirectAttributes redirectAttributes
    ) {
        try {
            item.setUsuario_id(USUARIO_ACTUAL_ID);
            item.setProducto_id(productoId);
            item.setTopping_id(toppingId);
            item.setCantidad(cantidadStr);
            
            // Lógica de Cálculo del Subtotal
            // 💡 NOTA: DEBES obtener el precio real del ProductoService
            double precioBase = 3.50; 
            int cantidad = Integer.parseInt(cantidadStr);
            double subtotalCalculado = cantidad * precioBase;
            
            item.setSubtotal(String.format("%.2f", subtotalCalculado)); 

            carritoService.guardarItem(item);
            redirectAttributes.addFlashAttribute("mensajeExito", "✅ Producto añadido al carrito.");
            
        } catch (NumberFormatException e) {
            redirectAttributes.addFlashAttribute("mensajeError", "❌ Cantidad inválida.");
        } catch (Exception e) {
             redirectAttributes.addFlashAttribute("mensajeError", "❌ Error al añadir el ítem: " + e.getMessage());
        }
        
        // Redirige a la vista del carrito
        return "redirect:/carrito"; 
    }

    // --------------------------------------------------------------------------
    // ✅ FUNCIÓN DE VISUALIZACIÓN Y SUMA TOTAL (GET)
    // --------------------------------------------------------------------------
    
    @GetMapping() // Mapeo a /carrito
    public String verCarrito(Model model) {
        var items = carritoService.listarItemsPorUsuario(USUARIO_ACTUAL_ID);
        
        double totalGlobal = 0.0;
        for (var item : items) {
            // Sumar todo los productos: convertimos el subtotal (String) a Double para sumar
            try {
                totalGlobal += Double.parseDouble(item.getSubtotal());
            } catch (NumberFormatException e) {
                System.err.println("Advertencia: Subtotal no es un número válido: " + item.getSubtotal());
            }
        }
        
        model.addAttribute("itemsCarrito", items); 
        model.addAttribute("totalGlobal", String.format("%.2f", totalGlobal)); 
        return "carrito"; 
    }

    // --------------------------------------------------------------------------
    // ✅ FUNCIÓN DE CANCELAR PEDIDO (Vaciar carrito)
    // --------------------------------------------------------------------------
    
    @GetMapping("/cancelar")
    public String cancelarPedido(RedirectAttributes redirectAttributes) {
        carritoService.vaciarCarrito(USUARIO_ACTUAL_ID);
        redirectAttributes.addFlashAttribute("mensajeExito", "🗑 Pedido cancelado. Carrito vaciado.");
        // CORREGIDO: Redirige a la vista de productos de usuario
        return "redirect:/productousuario"; 
    }

    // --------------------------------------------------------------------------
    // ✅ FUNCIÓN DE ELIMINAR UN ÍTEM ESPECÍFICO
    // --------------------------------------------------------------------------
    
    @GetMapping("/eliminar/{itemId}")
    public String eliminarItem(@PathVariable("itemId") Integer itemId, RedirectAttributes redirectAttributes) {
        carritoService.eliminarItem(itemId);
        redirectAttributes.addFlashAttribute("mensajeExito", "❌ Ítem eliminado del carrito.");
        return "redirect:/carrito";
    }
    // --------------------------------------------------------------------------
    // ✅ 5. FINALIZAR COMPRA (Calcula Total, Vacía y Redirige al Panel)
    // --------------------------------------------------------------------------
    
    @GetMapping("/finalizar")
    public String finalizarCompra(RedirectAttributes redirectAttributes) {
        // 1. Obtener los ítems para calcular el total antes de borrarlos
        var items = carritoService.listarItemsPorUsuario(USUARIO_ACTUAL_ID);
        
        if (items.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensajeError", "❌ Tu carrito está vacío. Agrega productos antes de finalizar.");
            return "redirect:/carrito";
        }

        double totalGlobal = 0.0;
        for (var item : items) {
            try {
                totalGlobal += Double.parseDouble(item.getSubtotal());
            } catch (NumberFormatException e) {
                // Ignorar errores de parseo
            }
        }
        
        // 2. Vaciar el carrito (Simulando que se procesó la compra)
        carritoService.vaciarCarrito(USUARIO_ACTUAL_ID);
        
        // 3. Crear el mensaje de éxito con el monto total
        String mensaje = String.format("¡Compra realizada con éxito! 🎉 Total pagado: $%s", String.format("%.2f", totalGlobal));
        redirectAttributes.addFlashAttribute("mensajeExito", mensaje);
        
        // 4. Redirigir al Panel Principal (/usuario)
        return "redirect:/usuario";
    }
}