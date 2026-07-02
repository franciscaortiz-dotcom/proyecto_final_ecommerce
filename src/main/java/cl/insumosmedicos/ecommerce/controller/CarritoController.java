package cl.insumosmedicos.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

import cl.insumosmedicos.ecommerce.model.Producto;
import cl.insumosmedicos.ecommerce.repository.ProductoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
@SessionAttributes("carrito")
public class CarritoController {

    @Autowired
    private ProductoRepository productoRepository;

    @ModelAttribute("carrito")
    public Map<Producto, Integer> inicializarCarrito() {
        return new HashMap<>(); 
    }

    @GetMapping("/carrito")
    public String verCarrito(@ModelAttribute("carrito") Map<Producto, Integer> carrito, Model model) {
        
        Map<Producto, Integer> carritoSeguro = (carrito != null) ? carrito : new HashMap<>();
        
        double total = 0.0;
        int cantidadTotal = 0; 

       
        for (Map.Entry<Producto, Integer> entry : carritoSeguro.entrySet()) {
            Producto p = entry.getKey();
            Integer cantidad = entry.getValue();
            
        
            total += (p.getPrecio() * cantidad);
            cantidadTotal += cantidad;
        }
        
        model.addAttribute("listaProductos", carritoSeguro);
        model.addAttribute("total", total);
        model.addAttribute("cantidadTotal", cantidadTotal);
        
        return "carrito";
    }




    @PostMapping("/carrito/agregar/{id}")
    public String agregar(@PathVariable int id, @ModelAttribute("carrito") Map<Producto, Integer> carrito) {
        productoRepository.findById(id).ifPresent(prod -> {
            
            carrito.put(prod, carrito.getOrDefault(prod, 0) + 1);
        });
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/quitar/{id}")
    public String quitar(@PathVariable int id, @ModelAttribute("carrito") Map<Producto, Integer> carrito) {
        carrito.keySet().removeIf(p -> p.getIdProducto() == id);
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/actualizar")
    public String actualizar(@RequestParam int id, @RequestParam int cantidad, @ModelAttribute("carrito") Map<Producto, Integer> carrito) {
        for (Producto p : carrito.keySet()) {
            if (p.getIdProducto() == id) {
                carrito.put(p, cantidad);
                break;
            }
        }
        return "redirect:/carrito";
    }
}



