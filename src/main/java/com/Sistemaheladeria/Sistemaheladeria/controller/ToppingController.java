/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaTopping;
import com.Sistemaheladeria.Sistemaheladeria.service.ToppingService;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/topping")
public class ToppingController {
    
     @Autowired
    
      private ToppingService toppingservice;
    
    @GetMapping
    
    
     public  List <HeladeriaTopping> lista(){
    
       return toppingservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaTopping insertar(@RequestBody HeladeriaTopping topping){
        
        
      return  toppingservice.insertar(topping);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaTopping actualizar (@RequestBody HeladeriaTopping topping){
        
        return toppingservice.actualizar(topping);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    public void eliminar(@RequestBody HeladeriaTopping topping){
        
        
        toppingservice.eliminar(topping);
        
        
    
    
    
    }
    
   
    
}
