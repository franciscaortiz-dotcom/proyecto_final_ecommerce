package cl.insumosmedicos.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import cl.insumosmedicos.ecommerce.model.Usuario;
import cl.insumosmedicos.ecommerce.service.UsuarioService;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }
    
    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "accesoDenegado"; 
    }
}