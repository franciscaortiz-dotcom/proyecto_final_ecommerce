package cl.insumosmedicos.ecommerce.service;

import cl.insumosmedicos.ecommerce.model.Usuario;
import cl.insumosmedicos.ecommerce.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder; 
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; 

    
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));
    }

    
    public String registrarUsuario(Usuario usuario) {
        
        if (usuario.getNombre().trim().isEmpty() || 
            usuario.getApellido().trim().isEmpty() || 
            usuario.getEmail().trim().isEmpty() || 
            usuario.getContrasena().trim().isEmpty()) {
            return "Todos los campos son obligatorios.";
        }

        
        Optional<Usuario> usuarioExistente = usuarioRepository.findByEmail(usuario.getEmail());
        if (usuarioExistente.isPresent()) {
            return "El correo electrónico ya está registrado.";
        }

        
        String passwordEncriptada = passwordEncoder.encode(usuario.getContrasena());
        usuario.setContrasena(passwordEncriptada);
        
       
        usuario.setRol("CLIENT");
        
        
        usuarioRepository.save(usuario);
        return "OK"; 
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }
}

