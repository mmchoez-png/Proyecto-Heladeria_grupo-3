
package com.Sistemaheladeria.Sistemaheladeria.controller.front;
import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaProductos;
import com.Sistemaheladeria.Sistemaheladeria.service.ProductoServices;
import java.util.List;
import org.springframework.stereotype.Controller; // Asegúrate de esta importación
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.beans.factory.annotation.Autowired;


public class ProductoView {


    @Autowired 
    private ProductoServices productoService; 

    @GetMapping("/gestionproducto") 
    public String mostrarGestionProductos(Model model) {
        
        // 1. Obtiene la lista completa desde la base de datos
        List<HeladeriaProductos> listaProductos = productoService.listar();
        
        // 2. Adjunta la lista al modelo con el nombre 'listaProductos'
        model.addAttribute("listaProductos", listaProductos);
        
        // 3. Retorna la vista gestionproducto.html
        return "gestionproducto"; 
    }
}
    

