/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPedido;
import com.Sistemaheladeria.Sistemaheladeria.repository.Pedido;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;




@Service
public class PedidoService {
    
         @Autowired
     
     
     private Pedido pedidorepo;
    
    public HeladeriaPedido insertar (HeladeriaPedido pedido){
        
        
        return pedidorepo.save(pedido);
        
    }
    
    public HeladeriaPedido actualizar (HeladeriaPedido pedido){
        
        
         return pedidorepo.save(pedido);
    
    }
    
    public List <HeladeriaPedido> listar(){
        
        
        return pedidorepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaPedido pedido){
        
        pedidorepo.delete(pedido);
        
       
    
    }
    
    
}
