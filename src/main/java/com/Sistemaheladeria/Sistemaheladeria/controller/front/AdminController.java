/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller.front;

import com.Sistemaheladeria.Sistemaheladeria.service.ProductoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class AdminController {

    public class GestionController {

        @Autowired
        private ProductoServices productoService; // Inyecta el servicio para obtener los datos

        // Este método maneja la URL a la que te redirige el POST
        @GetMapping("/gestionproducto")
        public String mostrarGestionProductos(Model model) {

            // 1. OBTENER la lista de productos de la base de datos
            model.addAttribute("listaProductos", productoService.listar());

            // 2. Retornar el nombre del archivo HTML (gestionproducto.html)
            return "gestionproducto";
        }
    }

}
