package techshop.interfaz;

import techshop.modelo.Producto;
import techshop.modelo.ProductoAlimenticio;
import techshop.modelo.ProductoElectronico;
import techshop.repositorio.*;
import techshop.servicio.*;

import java.time.LocalDate;

public class Aplicacion {

    public static void main(String[] args) {

        ProductoRepositorio productoRepo = new ProductoRepositorioEnMemoria();
        CarritoRepositorio carritoRepo = new CarritoRepositorioEnMemoria();
        InventarioServicio inventarioServicio = new InventarioServicio(productoRepo);
        CarritoServicio carritoServicio = new CarritoServicio(carritoRepo);
        VentaServicio ventaServicio = new VentaServicio();
        // Lista de Productos a mostrar
        inventarioServicio.cargarProducto(new ProductoElectronico("101", "Laptop Gamer", 1200.00, 5, 12));
        inventarioServicio.cargarProducto(new ProductoElectronico("102", "Mouse Inalámbrico", 25.50, 20, 6));
        inventarioServicio.cargarProducto(new ProductoElectronico("103", "Teclado Mecánico", 80.00, 8, 12));
        inventarioServicio.cargarProducto(new ProductoElectronico("104", "Monitor 24\"", 150.00, 0, 12)); // sin stock
        inventarioServicio.cargarProducto(new ProductoAlimenticio("201", "Manzanas", 3.99, 30, LocalDate.now().plusDays(5)));

        MenuPrincipal menu = new MenuPrincipal(
                inventarioServicio,
                carritoServicio,
                ventaServicio
        );

        menu.iniciar();
    }
}