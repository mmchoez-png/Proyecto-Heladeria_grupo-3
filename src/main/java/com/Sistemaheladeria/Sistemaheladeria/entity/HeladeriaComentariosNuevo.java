package com.Sistemaheladeria.Sistemaheladeria.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "comentarios_nuevos") // Nueva tabla para evitar conflictos
public class HeladeriaComentariosNuevo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    // El ID del usuario que comenta
    private String usuarioId; 
    
    private String estrellas; // Calificación (ej: "5")
    
    @Column(columnDefinition = "TEXT")
    private String textoComentario; // El texto de la opinión
    
    private String fechaPublicacion; 

    // Constructor vacío
    public HeladeriaComentariosNuevo() {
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

    public String getEstrellas() {
        return estrellas;
    }

    public void setEstrellas(String estrellas) {
        this.estrellas = estrellas;
    }

    public String getTextoComentario() {
        return textoComentario;
    }

    public void setTextoComentario(String textoComentario) {
        this.textoComentario = textoComentario;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }
}
