package techshop.servicio;

import techshop.modelo.Producto;
import techshop.repositorio.ProductoRepositorio;
import techshop.servicio.excepciones.StockInsuficienteException;

public class InventarioServicio {

    public ProductoRepositorio productoRepositorio;

    public InventarioServicio(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    public Producto buscarPorId(String id) {
        return productoRepositorio.buscarPorId(id);
    }

    public void validarStock(Producto producto, int cantidad) throws StockInsuficienteException {
        if (producto.getStock() < cantidad) {
            throw new StockInsuficienteException(
                    "Stock insuficiente. Disponible: " + producto.getStock()
            );
        }
    }

    public void reducirStock(Producto producto, int cantidad) {
        producto.reducirStock(cantidad);
        productoRepositorio.actualizar(producto);
    }

    public void cargarProducto(Producto producto) {
        productoRepositorio.guardar(producto);
    }
}
