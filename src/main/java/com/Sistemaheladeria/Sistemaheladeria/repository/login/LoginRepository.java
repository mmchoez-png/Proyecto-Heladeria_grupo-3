package com.Sistemaheladeria.Sistemaheladeria.repository.login; // Asegúrate de que este paquete sea correcto

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import org.springframework.data.jpa.repository.JpaRepository; // <-- Importación crucial
import org.springframework.stereotype.Repository;

/**
 * Interfaz de Repositorio para la Entidad HeladeriaUsuario.
 */
@Repository
// Debe ser una INTERFACE y debe extender JpaRepository
public interface LoginRepository extends JpaRepository<HeladeriaUsuario, Long> { 
    // ^ Asumo que el ID de HeladeriaUsuario es de tipo Long

    /**
     * Spring implementa este método automáticamente para buscar un usuario por correo.
     */
    HeladeriaUsuario findByCorreo(String correo);
}