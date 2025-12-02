package techshop.modelo;

import java.time.LocalDate;

public class ProductoAlimenticio extends Producto {

    private LocalDate fechaCaducidad;

    public ProductoAlimenticio(String id, String nombre, double precioBase, int stock, LocalDate fechaCaducidad) {
        super(id, nombre, precioBase, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }
}