package com.Sistemaheladeria.Sistemaheladeria.repository; 

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaComentariosNuevo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComentarioNuevosRepository extends JpaRepository<HeladeriaComentariosNuevo, Integer> {
    // Listo para usar el método save()
}
