/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaCategoria;
import com.Sistemaheladeria.Sistemaheladeria.repository.Categoria;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CategoriaService {
    
  @Autowired
     
     
     private Categoria Categoriarepo;
    
    public HeladeriaCategoria insertar (HeladeriaCategoria catego){
        
        
        return Categoriarepo.save(catego);
        
    }
    
    public HeladeriaCategoria actualizar (HeladeriaCategoria catego){
        
        
         return Categoriarepo.save(catego);
    
    }
    
    public List <HeladeriaCategoria> listar(){
        
        
        return Categoriarepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaCategoria catego){
        
        Categoriarepo.delete(catego);
        
       
    
    }
    

    
}

