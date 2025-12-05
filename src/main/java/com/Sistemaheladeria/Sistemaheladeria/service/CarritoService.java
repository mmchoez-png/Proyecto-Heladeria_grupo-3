package com.Sistemaheladeria.Sistemaheladeria.service;

import com.Sistemaheladeria.Sistemaheladeria.entity.HeladeriaCarrito;
import com.Sistemaheladeria.Sistemaheladeria.repository.Carrito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarritoService {

    @Autowired
    private Carrito carritoRepository;

    /**
     * Guarda o actualiza un ítem en el carrito.
     */
    public HeladeriaCarrito guardarItem(HeladeriaCarrito item) {
        // Nota: El subtotal debe venir calculado en el Controller antes de llamar a guardar.
        return carritoRepository.save(item);
    }

    /**
     * Lista todos los ítems del carrito de un usuario, utilizando el método @Query del repositorio.
     */
    public List<HeladeriaCarrito> listarItemsPorUsuario(String usuarioId) {
        return carritoRepository.findItemsByUsuarioId(usuarioId);
    }

    /**
     * Elimina un ítem específico del carrito por su ID.
     */
    public void eliminarItem(Integer itemId) {
        carritoRepository.deleteById(itemId);
    }

    /**
     * Vacía completamente el carrito de un usuario (Funcionalidad "Cancelar").
     */
    public void vaciarCarrito(String usuarioId) {
        List<HeladeriaCarrito> items = carritoRepository.findItemsByUsuarioId(usuarioId);
        carritoRepository.deleteAll(items);
    }
}