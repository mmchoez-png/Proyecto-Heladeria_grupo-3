package com.Sistemaheladeria.Sistemaheladeria.service;


import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaComentariosNuevo;

import com.Sistemaheladeria.Sistemaheladeria.repository.ComentarioNuevosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ComentarioNuevoService {

    @Autowired
    private ComentarioNuevosRepository comentarioNuevoRepository;

    @Transactional
    public void guardarComentario(String usuarioId, String estrellas, String opinion) {
        
        HeladeriaComentariosNuevo nuevo = new HeladeriaComentariosNuevo();
        
        String fechaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        nuevo.setUsuarioId(usuarioId);
        nuevo.setEstrellas(estrellas);
        nuevo.setTextoComentario(opinion); // El texto del formulario va aquí
        nuevo.setFechaPublicacion(fechaActual); 

        comentarioNuevoRepository.save(nuevo);
    }
}
