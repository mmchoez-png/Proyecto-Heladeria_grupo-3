package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.repository.Usuario; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// Importación clave para garantizar que la escritura a la DB funcione
import jakarta.transaction.Transactional; 

@Service
public class PerfilService {

    @Autowired
    private Usuario usuarioRepository; 

    public HeladeriaUsuario obtenerPerfil(String cedula) {
        return usuarioRepository.findByCedula(cedula)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con cédula: " + cedula));
    }

    /**
     * Método clave para la actualización.
     * La anotación @Transactional es crucial para que JPA persista los cambios.
     */
    @Transactional
    public HeladeriaUsuario actualizarDatos(String cedula, String nombre, String correo, String nuevaContrasena) {
        
        // 1. Obtiene la entidad existente de la DB (está en estado 'managed')
        HeladeriaUsuario usuarioExistente = obtenerPerfil(cedula);
        
        // 2. Modifica los campos
        usuarioExistente.setNombre_completo(nombre);
        usuarioExistente.setCorreo(correo);
        
        if (nuevaContrasena != null && !nuevaContrasena.trim().isEmpty()) {
            usuarioExistente.setContrasena(nuevaContrasena); 
        }
        
        // 3. Guarda explícitamente y retorna. Con @Transactional, esto asegura la persistencia.
        return usuarioRepository.save(usuarioExistente);
    }
}