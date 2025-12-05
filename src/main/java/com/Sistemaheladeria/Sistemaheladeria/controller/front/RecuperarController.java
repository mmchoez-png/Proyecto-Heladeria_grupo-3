
package com.Sistemaheladeria.Sistemaheladeria.controller.front;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class RecuperarController {

    // Si tu lógica de email ya está implementada aquí, no necesitas cambiar nada
    @PostMapping("/RecuperarClaveServlet")
    public String handleRecuperarClave(@RequestParam("email") String userEmail) {
        
        // *IMPORTANTE*: Asegúrate de que aquí llamas a un servicio que realmente envíe el email.
        // Si no lo haces, solo se hace la redirección y el email no se envía.

        // Redirección con parámetros. Esto es CORRECTO para mostrar el mensaje en login.html
        return "redirect:/login?enviado=true&email=" + userEmail;
    
}
}
