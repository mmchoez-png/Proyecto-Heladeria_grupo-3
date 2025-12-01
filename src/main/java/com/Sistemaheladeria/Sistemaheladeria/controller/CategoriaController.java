
package com.Sistemaheladeria.Sistemaheladeria.controller;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaCategoria;
import com.Sistemaheladeria.Sistemaheladeria.service.CategoriaService;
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
@RequestMapping("/api/categoria")
public class CategoriaController {
    @Autowired
    
      private CategoriaService categoriaservice;
    
    @GetMapping
    
    
     public  List <HeladeriaCategoria> lista(){
    
       return categoriaservice.listar();
    }
    
    @PostMapping
    @Transactional
    public HeladeriaCategoria insertar(@RequestBody HeladeriaCategoria categoria){
        
        
      return  categoriaservice.insertar(categoria);
    
    
      
      
    
    }
    @PutMapping
    @Transactional
    public HeladeriaCategoria actualizar (@RequestBody HeladeriaCategoria categoria){
        
        return categoriaservice.actualizar(categoria);
    
    
    }
    
    
    @DeleteMapping
    @Transactional
    
    
    
    public void eliminar(@RequestBody HeladeriaCategoria categoria){
        
        
        categoriaservice.eliminar(categoria);
        
        
    
    
    
    }
    
    
    
    
}
