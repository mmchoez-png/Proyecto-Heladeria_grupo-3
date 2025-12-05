/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.repository;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaProductos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List; // Importación necesaria

@Repository
public interface Productos extends JpaRepository<HeladeriaProductos, Integer>{

    // ✅ NUEVO MÉTODO: Busca productos filtrando por el campo 'estado'
    List<HeladeriaProductos> findByEstado(String estado);

}