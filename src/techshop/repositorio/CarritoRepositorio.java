package techshop.repositorio;

import techshop.modelo.Producto;
import java.util.List;

public interface CarritoRepositorio {

    void agregarProducto(Producto producto);

    List<Producto> obtenerCarrito();

    void limpiarCarrito();
}
