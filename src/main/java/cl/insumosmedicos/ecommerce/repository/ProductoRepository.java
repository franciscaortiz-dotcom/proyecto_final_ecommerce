package cl.insumosmedicos.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.insumosmedicos.ecommerce.model.Producto;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    
    
    List<Producto> findByIdCategoria(int idCategoria);

   
    List<Producto> findAllByOrderByIdProductoAsc();
}