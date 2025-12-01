/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaCarrito;
import com.Sistemaheladeria.Sistemaheladeria.repository.Carrito;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;




@Service
public class CarritoService {
    @Autowired
     
     private Carrito carritorepo;
    
    public HeladeriaCarrito insertar (HeladeriaCarrito carrito){
        
        
        return carritorepo.save(carrito);
        
    }
    
    public HeladeriaCarrito actualizar (HeladeriaCarrito carrito){
        
        
         return carritorepo.save(carrito);
    
    }
    
    public List <HeladeriaCarrito> listar(){
        
        
        return carritorepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaCarrito carrito){
        
        carritorepo.delete(carrito);
        
       
    
    }
    

    
}

