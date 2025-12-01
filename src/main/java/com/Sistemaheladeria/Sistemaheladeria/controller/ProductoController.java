/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaProductos;
import com.Sistemaheladeria.Sistemaheladeria.service.ProductoServices;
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
@RequestMapping("/api/producto")
public class ProductoController {
    
     @Autowired
    
      private ProductoServices productoservice;
    
    @GetMapping
    
    
     public  List <HeladeriaProductos> lista(){
    
       return productoservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaProductos insertar(@RequestBody HeladeriaProductos producto){
        
        
      return  productoservice.insertar(producto);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaProductos actualizar (@RequestBody HeladeriaProductos producto){
        
        return productoservice.actualizar(producto);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    
    public void eliminar(@RequestBody HeladeriaProductos producto){
        
        
        productoservice.eliminar(producto);
        
        
    
    
    
    }
    
   
    
}
