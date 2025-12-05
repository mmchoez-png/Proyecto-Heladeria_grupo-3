package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaProductos;
import com.Sistemaheladeria.Sistemaheladeria.repository.Productos;
import java.util.List;
import java.util.Optional; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoServices {
    
    @Autowired
    private Productos productoRepo; 
    
    // Inserta un nuevo producto
    public HeladeriaProductos insertar (HeladeriaProductos producto){
        return productoRepo.save(producto);
    }
    
    // Actualiza un producto existente
    public HeladeriaProductos actualizar (HeladeriaProductos producto){
         return productoRepo.save(producto);
    }
    
    // LISTAR TODOS (Para el Administrador - Muestra Activos e Inactivos)
    public List <HeladeriaProductos> listar(){
        return productoRepo.findAll();
    }
    
    // ✅ NUEVO MÉTODO (Para el Usuario - Muestra SOLO Activos)
    public List<HeladeriaProductos> listarActivos() {
        return productoRepo.findByEstado("Activo");
    }
    
    public void eliminar (HeladeriaProductos producto){
        productoRepo.delete(producto);
    }
    
    // Buscar por ID (para editar)
    public Optional<HeladeriaProductos> buscarPorId(Integer id) {
        return productoRepo.findById(id);
    }
}