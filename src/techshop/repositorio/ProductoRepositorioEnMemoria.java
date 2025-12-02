package techshop.repositorio;

import techshop.modelo.Producto;
import java.util.*;

public class ProductoRepositorioEnMemoria implements ProductoRepositorio {

    private Map<String, Producto> productos = new HashMap<>();

    @Override
    public void guardar(Producto producto) {
        productos.put(producto.getId(), producto);
    }

    @Override
    public Producto buscarPorId(String id) {
        return productos.get(id);
    }

    @Override
    public List<Producto> obtenerTodos() {
        return new ArrayList<>(productos.values());
    }

    @Override
    public void actualizar(Producto producto) {
        productos.put(producto.getId(), producto);
    }
}
