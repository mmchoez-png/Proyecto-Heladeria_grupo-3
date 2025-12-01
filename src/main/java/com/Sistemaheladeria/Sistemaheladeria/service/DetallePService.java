/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaDetallePedido;
import com.Sistemaheladeria.Sistemaheladeria.repository.DetallePedido;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class DetallePService {
     @Autowired
     
     
     private DetallePedido detalleprepo;
    
    public HeladeriaDetallePedido insertar (HeladeriaDetallePedido detalle){
        
        
        return detalleprepo.save(detalle);
        
    }
    
    public HeladeriaDetallePedido actualizar (HeladeriaDetallePedido detalle){
        
        
         return detalleprepo.save(detalle);
    
    }
    
    public List <HeladeriaDetallePedido> listar(){
        
        
        return detalleprepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaDetallePedido detalle){
        
        detalleprepo.delete(detalle);
        
       
    
    }
    

    
}

    

