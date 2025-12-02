package techshop.repositorio;

import techshop.modelo.Producto;
import java.util.*;

public class CarritoRepositorioEnMemoria implements CarritoRepositorio {

    private List<Producto> carrito = new ArrayList<>();

    @Override
    public void agregarProducto(Producto producto) {
        carrito.add(producto);
    }

    @Override
    public List<Producto> obtenerCarrito() {
        return new ArrayList<>(carrito);
    }

    @Override
    public void limpiarCarrito() {
        carrito.clear();
    }
}