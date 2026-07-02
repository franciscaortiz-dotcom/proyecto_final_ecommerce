package cl.insumosmedicos.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import cl.insumosmedicos.ecommerce.model.Producto;
import cl.insumosmedicos.ecommerce.repository.ProductoRepository;

@Controller
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    
    @GetMapping("/")
    public String listarProductos(@RequestParam(required = false) Integer categoria, Model model) {
        if (categoria == null) {
            model.addAttribute("productos", productoRepository.findAll());
        } else {
            model.addAttribute("productos", productoRepository.findByIdCategoria(categoria));
        }
        return "productos";
    }

    
    @GetMapping("/detalle")
    public String verDetalle(@RequestParam("id") int id, Model model) {
        
        Producto producto = productoRepository.findById(id).orElse(null);
         model.addAttribute("producto", producto);
        return "detalle"; 
    }
}

