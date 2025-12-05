package com.Sistemaheladeria.Sistemaheladeria.repository;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface Usuario extends JpaRepository<HeladeriaUsuario, Integer>{
    
    // Método clave para el PerfilService
    Optional<HeladeriaUsuario> findByCedula(String cedula);

    Optional<HeladeriaUsuario> findByCorreo(String correo);
}