package techshop.servicio;

import techshop.modelo.Producto;
import techshop.repositorio.CarritoRepositorio;

import java.util.List;

public class CarritoServicio {

    private CarritoRepositorio carritoRepositorio;

    public CarritoServicio(CarritoRepositorio carritoRepositorio) {
        this.carritoRepositorio = carritoRepositorio;
    }

    public void agregarProducto(Producto producto) {
        carritoRepositorio.agregarProducto(producto);
    }

    public List<Producto> obtenerCarrito() {
        return carritoRepositorio.obtenerCarrito();
    }

    public void limpiarCarrito() {
        carritoRepositorio.limpiarCarrito();
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : obtenerCarrito()) {
            total += p.calcularPrecioFinal();
        }
        return total;
    }
}
