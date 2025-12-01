/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaComentarios;
import com.Sistemaheladeria.Sistemaheladeria.service.ComentarioService;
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
@RequestMapping("/api/comentarios")
public class ComentariosController {
     @Autowired
    
      private ComentarioService comentarioservice;
    
    @GetMapping
    
    
     public  List <HeladeriaComentarios> lista(){
    
       return comentarioservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaComentarios insertar(@RequestBody HeladeriaComentarios comentario){
        
        
      return  comentarioservice.insertar(comentario);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaComentarios actualizar (@RequestBody HeladeriaComentarios comentario){
        
        return comentarioservice.actualizar(comentario);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    public void eliminar(@RequestBody HeladeriaComentarios comentario){
        
        
        comentarioservice.eliminar(comentario);
        
        
    
    
    
    }
    
    
}
