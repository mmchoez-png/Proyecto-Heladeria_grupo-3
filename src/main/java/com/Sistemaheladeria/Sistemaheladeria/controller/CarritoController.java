/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaCarrito;
import com.Sistemaheladeria.Sistemaheladeria.service.CarritoService;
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
@RequestMapping("/api/carrito")
public class CarritoController {
    
    @Autowired
    
      private CarritoService carritoservice;
    
    @GetMapping
    
    
     public  List <HeladeriaCarrito> lista(){
    
       return carritoservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaCarrito insertar(@RequestBody HeladeriaCarrito carrito){
        
        
      return  carritoservice.insertar(carrito);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaCarrito actualizar (@RequestBody HeladeriaCarrito carrito){
        
        return carritoservice.actualizar(carrito);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    public void eliminar(@RequestBody HeladeriaCarrito carrito){
        
        
        carritoservice.eliminar(carrito);
        
        
    
    
    
    }
    
    
    
    
    
}
