package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPortal;
import com.Sistemaheladeria.Sistemaheladeria.repository.PortalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class PortalService {

    @Autowired
    private PortalRepository portalRepository;

    @Transactional
    public void enviarConsulta(String usuarioId, String asunto, String mensaje) {
        
        HeladeriaPortal consulta = new HeladeriaPortal();
        
        // Obtener la fecha actual
        String fechaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        // Rellenar la Entidad
        consulta.setUsuarioId(usuarioId);
        consulta.setAsunto(asunto);
        consulta.setMensaje(mensaje);
        consulta.setFechaCreacion(fechaActual); 

        // Guardar en la base de datos
        portalRepository.save(consulta);
    }
}