// Archivo: UsuarioServices.java

package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.repository.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServices {
    
    @Autowired
    private Usuario usuarioRepo;
    
    // Método para listar todos los usuarios (usado por /gestionusuario)
    public List<HeladeriaUsuario> listar() {
        return usuarioRepo.findAll();
    }
    
    // Método para buscar por ID (usado si quieres cargar datos antes de editar)
    public Optional<HeladeriaUsuario> buscarPorId(Integer id) {
        return usuarioRepo.findById(id);
    }
    
    // Método para guardar/actualizar usuario (usado por /gestionusuario/guardar)
    public HeladeriaUsuario guardarOActualizar(HeladeriaUsuario usuario) {
        return usuarioRepo.save(usuario);
    }
    
    // Método para eliminar usuario (usado por /gestionusuario/eliminar)
    public void eliminar(HeladeriaUsuario usuario) {
        usuarioRepo.delete(usuario);
    }
}