package com.tecnologia.aritronix.controller;

import com.tecnologia.aritronix.model.Producto;
import com.tecnologia.aritronix.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class WebController {
    
    @Autowired
    private ProductoService productoService; // Servicio para manejar productos
    

    // Página principal - muestra el catálogo
    @GetMapping("/")
    public String index(Model model) {
        List<Producto> productos = productoService.listarTodos(); // Obtiene productos
        model.addAttribute("productos", productos); // Envía productos a la vista
        return "index";  // Renderiza index.html
    }
}