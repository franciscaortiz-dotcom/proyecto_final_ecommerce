package cl.insumosmedicos.ecommerce.controller;

import cl.insumosmedicos.ecommerce.model.Usuario;
import cl.insumosmedicos.ecommerce.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/register")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/register")
    public String registrarUsuario(@ModelAttribute("usuario") Usuario usuario, Model model) {
        String resultado = usuarioService.registrarUsuario(usuario);
        
        if (resultado.equals("OK")) {
            return "redirect:/login?exito"; 
        } else {
            model.addAttribute("error", resultado);
            return "registro";
        }
    }
}

