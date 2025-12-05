package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaComentarios;
import com.Sistemaheladeria.Sistemaheladeria.repository.Comentarios;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Opcional pero recomendado para save

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ComentarioService {

    @Autowired
    // 🟢 CORRECCIÓN: Usar el tipo de la interfaz correcta
    private Comentarios comentariosRepository; 

    @Transactional
    public void guardarComentario(String usuarioId, String estrellas, String opinion) {
        
        // 1. Crear una nueva instancia de la Entity
        HeladeriaComentarios comentario = new HeladeriaComentarios();
        
        // 2. Establecer la fecha actual
        String fechaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        // 3. Rellenar la Entity
        comentario.setUsuario_id(usuarioId);
        comentario.setEstrellas(estrellas);
        comentario.setOpinion(opinion); // Incluir el texto
        comentario.setFecha(fechaActual); 

        // 4. Guardar en la base de datos
        comentariosRepository.save(comentario);
    }
}