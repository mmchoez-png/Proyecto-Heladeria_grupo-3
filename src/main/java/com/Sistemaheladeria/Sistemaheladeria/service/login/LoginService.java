
package com.Sistemaheladeria.Sistemaheladeria.service.login;



import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.repository.login.LoginRepository; // Asumo este es el nombre de tu repositorio
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    private LoginRepository loginRepository; // Asegúrate de que el nombre de la variable coincida con tu Repositorio

    public HeladeriaUsuario autenticarUsuario(String correo, String contrasena) {

        // 1. Usa el método del repositorio para buscar por correo
        HeladeriaUsuario usuario = loginRepository.findByCorreo(correo);

        if (usuario != null) {
            // 2. Si el usuario existe, verifica la contraseña
            if (usuario.getContrasena().equals(contrasena)) {
                return usuario; // Autenticación exitosa
            }
             if (contrasena.equals(usuario.getContrasena())) {
            return usuario;
        }
        }
        
        
        return null; 
    }
    
 
       
    
}