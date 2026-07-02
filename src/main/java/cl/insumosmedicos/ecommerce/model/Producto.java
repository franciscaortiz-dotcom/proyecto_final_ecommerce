package cl.insumosmedicos.ecommerce.model;

import jakarta.persistence.*; 

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducto;
    
    private String nombre;
    private int idCategoria;
    private double precio;
    private String nombreCategoria;
    private String imagen; 
    private String descripcion;

    public Producto() {}

    public Producto(int idProducto, String nombre, int idCategoria, double precio, String nombreCategoria, String imagen) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.precio = precio;
        this.nombreCategoria = nombreCategoria;
        this.imagen = imagen;
    }

    
    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getNombreCategoria() { return nombreCategoria; }
    public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }

    public String getImagen() { return imagen; } 
    public void setImagen(String imagen) { this.imagen = imagen; } 
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

}

