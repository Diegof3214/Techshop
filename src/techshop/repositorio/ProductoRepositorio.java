package techshop.repositorio;

import techshop.modelo.Producto;
import java.util.List;

public interface ProductoRepositorio {

    void guardar(Producto producto);

    Producto buscarPorId(String id);

    List<Producto> obtenerTodos();

    void actualizar(Producto producto);
}
