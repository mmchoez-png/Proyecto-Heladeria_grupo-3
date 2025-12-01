/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaDetallePedido;
import com.Sistemaheladeria.Sistemaheladeria.service.DetallePService;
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
@RequestMapping("/api/detalle")
public class DetalleController {
    
    @Autowired
    
      private DetallePService detalleservice;
    
    @GetMapping
    
    
     public  List <HeladeriaDetallePedido> lista(){
    
       return detalleservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaDetallePedido insertar(@RequestBody HeladeriaDetallePedido detalle){
        
        
      return  detalleservice.insertar(detalle);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaDetallePedido actualizar (@RequestBody HeladeriaDetallePedido detalle){
        
        return detalleservice.actualizar(detalle);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    public void eliminar(@RequestBody HeladeriaDetallePedido detalle){
        
        
        detalleservice.eliminar(detalle);
        
        
    
    
    
    }
    
    
    
}
