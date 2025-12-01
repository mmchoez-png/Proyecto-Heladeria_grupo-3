/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaTopping;
import com.Sistemaheladeria.Sistemaheladeria.repository.Topping;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ToppingService {
    
     @Autowired
     
     
     private Topping toppingrepo;
    
    public HeladeriaTopping insertar (HeladeriaTopping topping){
        
        
        return toppingrepo.save(topping);
        
    }
    
    public HeladeriaTopping actualizar (HeladeriaTopping topping){
        
        
         return toppingrepo.save(topping);
    
    }
    
    public List <HeladeriaTopping> listar(){
        
        
        return toppingrepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaTopping topping){
        
        toppingrepo.delete(topping);
        
       
    
    }
    
    
    
}
