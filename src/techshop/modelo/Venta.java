package techshop.modelo;

import java.time.LocalDateTime;
import java.util.List;

public class Venta {

    private List<Producto> productosVendidos;
    private double total;
    private LocalDateTime fechaHora;

    public Venta(List<Producto> productosVendidos, double total) {
        this.productosVendidos  = productosVendidos;
        this.total = total;
        this.fechaHora = LocalDateTime.now(); // Fecha y hora de la venta
    }

    public List<Producto> getProductosVendidos() {
        return productosVendidos;
    }

    public double getTotal() {
        return total;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
}