
package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaUsuario;
import com.Sistemaheladeria.Sistemaheladeria.repository.Usuario;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class UsuarioService {
    
      @Autowired
     
     
     private Usuario usuariorepo;
    
    public HeladeriaUsuario insertar (HeladeriaUsuario user){
        
        
        return usuariorepo.save(user);
        
    }
    
    public HeladeriaUsuario actualizar (HeladeriaUsuario user){
        
        
         return usuariorepo.save(user);
    
    }
    
    public List <HeladeriaUsuario> listar(){
        
        
        return usuariorepo.findAll();
        
   
    }
    
    public void  eliminar (HeladeriaUsuario user){
        
        usuariorepo.delete(user);
        
       
    
    }
    

    
    
}
