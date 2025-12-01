/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPedido;
import com.Sistemaheladeria.Sistemaheladeria.service.PedidoService;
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
@RequestMapping("/api/pedido")
public class PedidoController {
    
    @Autowired
    
      private PedidoService pedidoservice;
    
    @GetMapping
    
    
     public  List <HeladeriaPedido> lista(){
    
       return pedidoservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaPedido insertar(@RequestBody HeladeriaPedido pedido){
        
        
      return  pedidoservice.insertar(pedido);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaPedido actualizar (@RequestBody HeladeriaPedido pedido){
        
        return pedidoservice.actualizar(pedido);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    public void eliminar(@RequestBody HeladeriaPedido pedido){
        
        
        pedidoservice.eliminar(pedido);
        
        
    
    
    
    }
    
    
    
}

    

