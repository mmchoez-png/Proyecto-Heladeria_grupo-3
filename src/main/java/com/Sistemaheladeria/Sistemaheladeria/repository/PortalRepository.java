package com.Sistemaheladeria.Sistemaheladeria.repository; 

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPortal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PortalRepository extends JpaRepository<HeladeriaPortal, Integer> {
    // Métodos CRUD básicos listos para usar (incluyendo save())
}