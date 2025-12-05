package com.Sistemaheladeria.Sistemaheladeria.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "comentarios") 
public class HeladeriaComentarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (unique =true, length= 5)
    private Integer id;
    
    private String usuario_id; 
    
    private String estrellas; 
    
    private String fecha; 
    
    private String opinion; 

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(String usuario_id) {
        this.usuario_id = usuario_id;
    }

    public String getEstrellas() {
        return estrellas;
    }

    public void setEstrellas(String estrellas) {
        this.estrellas = estrellas;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getOpinion() {
        return opinion;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

} 