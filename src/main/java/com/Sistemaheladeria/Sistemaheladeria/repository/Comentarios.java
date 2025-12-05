package com.Sistemaheladeria.Sistemaheladeria.repository; 

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaComentarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Comentarios extends JpaRepository<HeladeriaComentarios, Integer> {
    // JpaRepository proporciona save(), findAll(), etc., por defecto.
}