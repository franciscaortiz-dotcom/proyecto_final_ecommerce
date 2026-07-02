package cl.insumosmedicos.ecommerce.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.servlet.http.HttpSession;
import java.util.Map;
import cl.insumosmedicos.ecommerce.model.Producto;

@ControllerAdvice
public class GlobalControllerAdvice {

    @ModelAttribute("cantidadTotal")
    public int calcularTotal(HttpSession session) {
        
        Map<Producto, Integer> carrito = (Map<Producto, Integer>) session.getAttribute("carrito");
        
        if (carrito == null) return 0;
        
        
        return carrito.values().stream().mapToInt(Integer::intValue).sum();
    }
}

