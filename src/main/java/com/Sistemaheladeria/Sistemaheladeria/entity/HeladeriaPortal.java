package com.Sistemaheladeria.Sistemaheladeria.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "portal_consultas") // Nombre de la tabla en PostgreSQL
public class HeladeriaPortal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    // ID del usuario que envía la consulta
    private String usuarioId; 
    
    private String asunto; // Título del problema o consulta
    
    @Column(columnDefinition = "TEXT")
    private String mensaje; // Descripción detallada
    
    private String fechaCreacion; // Fecha y hora del envío

    // Constructor vacío
    public HeladeriaPortal() {
    }

    // --- GETTERS Y SETTERS ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}