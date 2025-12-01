/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaProductos;
import com.Sistemaheladeria.Sistemaheladeria.repository.Productos;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class ProductoServices {
    
     @Autowired
     
     
     private Productos productorepo;
    
    public HeladeriaProductos insertar (HeladeriaProductos producto){
        
        
        return productorepo.save(producto);
        
    }
    
    public HeladeriaProductos actualizar (HeladeriaProductos producto){
        
        
         return productorepo.save(producto);
    
    }
    
    public List <HeladeriaProductos> listar(){
        
        
        return productorepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaProductos producto){
        
        productorepo.delete(producto);
        
       
    
    }
    
    
    
}
