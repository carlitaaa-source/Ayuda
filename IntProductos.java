package interfaces;

import java.util.List;
import modelo.Producto;

public interface IntProductos {

    public int crearProducto(Producto producto);
    public List<Producto> listarProductos();
    public Producto obtenerProducto(String id); // obtener por producto_id
    public int actualizarProducto(Producto producto);
    public int eliminarProducto(String producto_id);
    public List<Producto> buscarProductosPorNombre(String nombre);
}
