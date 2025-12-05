package com.Sistemaheladeria.Sistemaheladeria.repository; 

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // Importar Query
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialRepository extends JpaRepository<HeladeriaPedido, Integer> {

    // CORRECCIÓN CLAVE: Usamos @Query para forzar la búsqueda por el nombre exacto del campo
    @Query("SELECT p FROM HeladeriaPedido p WHERE p.usuario_id = ?1")
    List<HeladeriaPedido> findByUsuario_id(String usuarioId); 
}