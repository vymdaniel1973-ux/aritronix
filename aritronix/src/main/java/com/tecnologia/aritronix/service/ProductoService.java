package com.tecnologia.aritronix.service;

import com.tecnologia.aritronix.model.Producto;
import com.tecnologia.aritronix.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository; // Repositorio para acceder a BD
    

     // Obtiene todos los productos de la base de datos
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }
    
     // Guarda un nuevo producto
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }
       // Elimina un producto por su ID
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}