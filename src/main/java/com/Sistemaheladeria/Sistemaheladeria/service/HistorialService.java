package com.Sistemaheladeria.Sistemaheladeria.service; 


import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaPedido;
import com.Sistemaheladeria.Sistemaheladeria.repository.HistorialRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class HistorialService {

    @Autowired
    private HistorialRepository historialRepository;

    public List<HeladeriaPedido> obtenerPedidosPorUsuario(String usuarioIdStr) {
        // CORRECCIÓN CLAVE: Llamar al nuevo método
        return historialRepository.findByUsuario_id(usuarioIdStr); 
        //                             
    }
}