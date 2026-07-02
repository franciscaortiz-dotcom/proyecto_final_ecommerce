package cl.insumosmedicos.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import cl.insumosmedicos.ecommerce.model.Producto;
import cl.insumosmedicos.ecommerce.service.ProductoService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ProductoService productoService; 

    @GetMapping("/products")
    public String gestionarProductos(Model model) {
        
    	model.addAttribute("listaProductos", productoService.obtenerTodos());
        return "admin/gestionProductos";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        productoService.eliminarProducto(id);
        return "redirect:/admin/products"; 
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Producto());
        return "admin/nuevoProducto"; 
    }

    
    @PostMapping("/guardar")
    public String guardarProducto(Producto producto) {
      
        productoService.guardar(producto); 
        return "redirect:/admin/products"; 
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
        model.addAttribute("producto", productoService.buscarPorId(id));
        return "admin/nuevoProducto"; 
    }
}

