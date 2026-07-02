package cl.insumosmedicos.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.insumosmedicos.ecommerce.model.Producto;
import cl.insumosmedicos.ecommerce.repository.ProductoRepository;
import java.util.List;

@Service
public class ProductoService {
    @Autowired
    private ProductoRepository repository;

    public List<Producto> obtenerTodos() {
        return repository.findAllByOrderByIdProductoAsc();
    }
    
    public void eliminarProducto(int id) {
        repository.deleteById(id);
    }
    
    public void guardar(Producto producto) {
        repository.save(producto);
    }
    
    public Producto buscarPorId(int id) {
        return repository.findById(id).orElse(null);
    }
}


