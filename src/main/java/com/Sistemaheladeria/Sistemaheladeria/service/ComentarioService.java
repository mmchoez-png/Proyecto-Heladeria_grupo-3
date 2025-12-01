/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaComentarios;
import com.Sistemaheladeria.Sistemaheladeria.repository.Comentarios;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class ComentarioService {
    
     @Autowired
     
     
     private Comentarios comentariorepo;
    
    public HeladeriaComentarios insertar (HeladeriaComentarios comenta){
        
        
        return comentariorepo.save(comenta);
        
    }
    
    public HeladeriaComentarios actualizar (HeladeriaComentarios comenta){
        
        
         return comentariorepo.save(comenta);
    
    }
    
    public List <HeladeriaComentarios> listar(){
        
        
        return comentariorepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaComentarios comenta){
        
        comentariorepo.delete(comenta);
        
       
    
    }
    

    
}


    

