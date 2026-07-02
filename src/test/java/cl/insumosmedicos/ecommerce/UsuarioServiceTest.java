package cl.insumosmedicos.ecommerce;

import cl.insumosmedicos.ecommerce.service.UsuarioService;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private UsuarioService usuarioService; 

    @Test
    void contextLoads() {
        
        assertThat(usuarioService).isNotNull();
    }
}