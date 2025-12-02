package techshop.interfaz;

import techshop.modelo.Producto;
import techshop.modelo.Ticket;
import techshop.modelo.Venta;
import techshop.servicio.CarritoServicio;
import techshop.servicio.InventarioServicio;
import techshop.servicio.VentaServicio;
import techshop.servicio.excepciones.StockInsuficienteException;

import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    private InventarioServicio inventarioServicio;
    private CarritoServicio carritoServicio;
    private VentaServicio ventaServicio;

    private Scanner sc = new Scanner(System.in);

    public MenuPrincipal(InventarioServicio inv, CarritoServicio car, VentaServicio ven) {
        this.inventarioServicio = inv;
        this.carritoServicio = car;
        this.ventaServicio = ven;
    }

    public void iniciar() {

        int opcion = 0;

        do {
            System.out.println("=======================");
            System.out.println("SISTEMA DE GESTIÓN: TECH-SHOP");
            System.out.println("=======================");
            System.out.println("1. Ver Catálogo de Productos");
            System.out.println("2. Ver Carrito de Compras");
            System.out.println("3. Pagar y Salir");
            System.out.println("4. Salir del sistema");
            System.out.println("=======================");
            System.out.print("Elige una opción (1-4): ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("[ERROR] Debe ingresar un número.");
                pausa();
                continue;
            }

            switch (opcion) {
                case 1 -> verCatalogo();
                case 2 -> verCarrito();
                case 3 -> pagar();
                case 4 -> System.out.println("Saliendo del sistema...");
                default -> {
                    System.out.println("Opción no válida.");
                    pausa();
                }
            }

        } while (opcion != 4);
    }

    private void verCatalogo() {

        System.out.println("\nCATÁLOGO DISPONIBLE:");
        for (Producto p : inventarioServicio.productoRepositorio.obtenerTodos()) {
            System.out.printf("%s - %-20s $%.2f  Stock: %d\n",
                    p.getId(),
                    p.getNombre(),
                    p.calcularPrecioFinal(),
                    p.getStock()
            );
        }

        System.out.println("\n> Seleccionaste: Ver Catálogo");
        System.out.print("Ingrese el ID del producto a agregar: ");
        String id = sc.nextLine();

        Producto prod = inventarioServicio.buscarPorId(id);

        if (prod == null) {
            System.out.println("[ERROR] El ID no existe.");
            pausa();
            return;
        }

        if (prod.getStock() == 0) {
            System.out.println("[ERROR] No hay stock disponible.");
            pausa();
            return;
        }

        System.out.print("Ingrese la cantidad: ");
        int cantidad;

        try {
            cantidad = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("[ERROR] Cantidad inválida.");
            pausa();
            return;
        }

        try {
            inventarioServicio.validarStock(prod, cantidad);
        } catch (StockInsuficienteException e) {
            System.out.println("[ERROR] " + e.getMessage());
            pausa();
            return;
        }

        inventarioServicio.reducirStock(prod, cantidad);

        for (int i = 0; i < cantidad; i++) {
            carritoServicio.agregarProducto(prod);
        }

        double subtotal = carritoServicio.calcularTotal();

        System.out.println("[INFO] Se agregaron " + cantidad + " unidades de '" + prod.getNombre() + "' al carrito.");
        System.out.println("[INFO] Subtotal actual: $" + String.format("%.2f", subtotal));

        pausa();
    }

    private void verCarrito() {

        List<Producto> carrito = carritoServicio.obtenerCarrito();

        if (carrito.isEmpty()) {
            System.out.println("\nEl carrito está vacío.");
            pausa();
            return;
        }

        double total = carritoServicio.calcularTotal();

        System.out.println("\nCARRITO DE COMPRAS:");
        for (Producto p : carrito) {
            System.out.printf("- %-20s $%.2f\n", p.getNombre(), p.calcularPrecioFinal());
        }

        System.out.printf("\nTOTAL ACTUAL: $%.2f\n", total);

        pausa();
    }

    private void pagar() {

        List<Producto> carrito = carritoServicio.obtenerCarrito();

        if (carrito.isEmpty()) {
            System.out.println("\nNo puedes pagar porque el carrito está vacío.");
            pausa();
            return;
        }

        double total = carritoServicio.calcularTotal();

        Venta venta = ventaServicio.procesarVenta(carrito, total);
        Ticket ticket = ventaServicio.generarTicket(venta);

        carritoServicio.limpiarCarrito();

        System.out.println("\n=== TICKET DE COMPRA ===");
        System.out.println(ticket.getContenido());

        pausa();
    }

    private boolean pausa() {
        System.out.println("Presione ENTER para continuar o escriba S para regresar...");
        String entrada = sc.nextLine();

        return entrada.equalsIgnoreCase("s");
    }

}
