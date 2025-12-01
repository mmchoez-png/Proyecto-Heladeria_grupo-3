/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.service.UsuarioService;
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
@RequestMapping("/api/usuario")
public class UsuarioController {
    
     @Autowired
    
      private UsuarioService usuarioservice;
    
    @GetMapping
    
    
     public  List <HeladeriaUsuario> lista(){
    
       return usuarioservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaUsuario insertar(@RequestBody HeladeriaUsuario usuario){
        
        
      return  usuarioservice.insertar(usuario);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaUsuario actualizar (@RequestBody HeladeriaUsuario usuario){
        
        return usuarioservice.actualizar(usuario);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    public void eliminar(@RequestBody HeladeriaUsuario usuario){
        
        
        usuarioservice.eliminar(usuario);
        
        
    
    
    
    }
    
   
}