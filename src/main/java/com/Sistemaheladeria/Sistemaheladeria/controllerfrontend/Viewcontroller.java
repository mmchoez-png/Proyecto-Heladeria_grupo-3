
package com.Sistemaheladeria.Sistemaheladeria.Controllerfrontend;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Viewcontroller {
    // Mapea la ruta raíz (ej. http://localhost:8083/) y /presentacion
    @GetMapping({"/", "/presentacion"})
    public String mostrarPresentacion() {
        // Spring Boot buscará la plantilla en /templates/Presentacion.html
        return "Presentacion"; 
    }
    
      @GetMapping({"/productos"})
    public String mostrarProductos() {
        // Spring Boot buscará la plantilla en /templates/Presentacion.html
        return "Productos"; 
    }

    // Mapea la ruta para Historia
    @GetMapping("/historia")
    public String mostrarHistoria() {
        // Spring Boot buscará la plantilla en /templates/Historia.html
        return "Historia";
    }

    @GetMapping("/usuario")
    public String mostrarPanelUsuario() {
        // Esto devolverá tu plantilla 'inicio_usuario.html'
        return "inicio_usuario"; 
    }
    
    // Mapeo para el panel de administrador
    @GetMapping("/inicioadmin")
    public String mostrarPanelAdmin() {
        // Esto devolverá la plantilla 'inicio_admin.html'
        return "inicio_admin"; 
    }

    // Mapea la ruta para registro
    @GetMapping("/registro")
    public String mostrarRegistro() {
        // Spring Boot buscará la plantilla en /templates/registro.html
        return "registro"; 
    }
     @GetMapping("/cambiar")
    public String mostrarcambiar() {
        // Spring Boot buscará la plantilla en /templates/registro.html
        return "cambiar"; 
    }
     @GetMapping("/recuperar")
    public String mostrarrecuperar() {
      
        return "recuperar"; 
    }
     @GetMapping("/soporte")
    public String mostrarSoporte() {
      
        return "soporte"; 
    }
   @GetMapping("/productousuario")
    public String mostrarProductoUsuario() {
      
        return "productousuario"; 
    }
   
       @GetMapping("/histrorial")
    public String mostrarHistorial() {
      
        return "historial"; 
    }
        @GetMapping("/gestionproducto")
    public String mostrarGestionProducto() {
      
        return "gestionproducto"; 
    }
          @GetMapping("/editar")
    public String mostrarEditar() {
      
        return "editar"; 
    }
            @GetMapping("/comentarios")
    public String mostrarComentarios() {
      
        return "comentarios"; 
    }
              @GetMapping("/carrito")
    public String mostrarCarrito() {
      
        return "carrito"; 
    }
    

    
}
