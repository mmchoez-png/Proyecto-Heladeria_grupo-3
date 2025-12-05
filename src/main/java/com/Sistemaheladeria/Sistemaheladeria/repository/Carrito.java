package com.Sistemaheladeria.Sistemaheladeria.repository;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

// Asume que la entidad es HeladeriaCarrito y el ID es Integer
public interface Carrito extends JpaRepository<HeladeriaCarrito, Integer> {
    
    // Solución: Usar JPQL para buscar por el nombre EXACTO del campo en la Entity (c.usuario_id)
    @Query("SELECT c FROM HeladeriaCarrito c WHERE c.usuario_id = :usuarioId")
    List<HeladeriaCarrito> findItemsByUsuarioId(@Param("usuarioId") String usuarioId);
}