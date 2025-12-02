package techshop.servicio;

import techshop.modelo.Producto;
import techshop.modelo.Ticket;
import techshop.modelo.Venta;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class VentaServicio {

    private List<Venta> historialVentas = new ArrayList<>(); // Lista para almacenar el historial de ventas

    public Venta procesarVenta(List<Producto> productos, double total) {

        Venta venta = new Venta(productos, total);
        historialVentas.add(venta);

        return venta;
    }

    public Ticket generarTicket(Venta venta) {

        StringBuilder sb = new StringBuilder();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"); // Formato de hora y fecha que se mostrará en el ticket

        sb.append("==========================\n");
        sb.append("         TECH-SHOP\n");
        sb.append("==========================\n");
        sb.append("Fecha: " + venta.getFechaHora().format(formato) + "\n\n");

        sb.append("PRODUCTOS:\n");
        for (Producto p : venta.getProductosVendidos()) {
            sb.append(String.format(" - %-20s $%.2f\n",
                    p.getNombre(),
                    p.calcularPrecioFinal()));
        }

        sb.append("\nTOTAL: $" + String.format("%.2f", venta.getTotal()) + "\n");
        sb.append("==========================\n");

        return new Ticket(sb.toString());
    }

    public List<Venta> obtenerHistorial() {
        return historialVentas;
    }
}
