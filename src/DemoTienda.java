import java.util.*;

public class DemoTienda {

    public static void main(String[] args) {

        Map<String, DemoProducto> inventario = new HashMap<>();

        inventario.put("101", new DemoProducto("101", "Laptop Gamer", 1200.00, 5));
        inventario.put("102", new DemoProducto("102", "Mouse Inalámbrico", 25.50, 20));
        inventario.put("103", new DemoProducto("103", "Teclado Mecánico", 80.00, 8));
        inventario.put("104", new DemoProducto("104", "Monitor 24\"", 150.00, 0)); // sin stock

        List<DemoProducto> carrito = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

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

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("\nCATÁLOGO DISPONIBLE:");
                    inventario.values().forEach(System.out::println);

                    System.out.println("\n> Seleccionaste: Ver Catálogo");
                    System.out.print("Ingrese el ID del producto a agregar: ");
                    String pid = sc.next();

                    if (!inventario.containsKey(pid)) {
                        System.out.println("[ERROR] ID no válido.");
                        System.out.println("Presione ENTER para volver al menú...");
                        sc.nextLine(); sc.nextLine();
                        break;
                    }

                    DemoProducto prodSel = inventario.get(pid);

                    if (prodSel.getStock() == 0) {
                        System.out.println("[ERROR] No hay stock disponible.");
                        System.out.println("Presione ENTER para volver al menú...");
                        sc.nextLine(); sc.nextLine();
                        break;
                    }

                    System.out.print("Ingrese la cantidad: ");
                    int cantidad = sc.nextInt();

                    if (cantidad <= 0) {
                        System.out.println("[ERROR] Cantidad inválida.");
                        System.out.println("Presione ENTER para volver al menú...");
                        sc.nextLine(); sc.nextLine();
                        break;
                    }

                    if (cantidad > prodSel.getStock()) {
                        System.out.println("[ERROR] No hay suficiente stock.");
                        System.out.println("Stock disponible: " + prodSel.getStock());
                        System.out.println("Presione ENTER para volver al menú...");
                        sc.nextLine(); sc.nextLine();
                        break;
                    }

                    for (int x = 0; x < cantidad; x++) {
                        carrito.add(prodSel);
                        prodSel.reducirStock();
                    }

                    double subtotal = 0;
                    for (DemoProducto p2 : carrito) subtotal += p2.getPrecio();

                    System.out.println("[INFO] Se agregaron " + cantidad +
                            " unidades de '" + prodSel.getNombre() + "' al carrito.");
                    System.out.println("[INFO] Subtotal actual: $" + subtotal);

                    System.out.println("Presione ENTER para volver al menú...");
                    sc.nextLine(); sc.nextLine();
                    break;

                case 2:
                    if (carrito.isEmpty()) {
                        System.out.println("\nEl carrito está vacío.");
                        System.out.println("Presione ENTER para volver al menú...");
                        sc.nextLine(); sc.nextLine();
                        break;
                    }

                    double total2 = 0;
                    System.out.println("\nCARRITO DE COMPRAS:");
                    for (DemoProducto prod : carrito) {
                        System.out.println("- " + prod.getNombre() + " ($" + prod.getPrecio() + ")");
                        total2 += prod.getPrecio();
                    }
                    System.out.println("TOTAL ACTUAL: $" + total2);

                    System.out.println("Presione ENTER para volver al menú...");
                    sc.nextLine(); sc.nextLine();
                    break;

                case 3:
                    if (carrito.isEmpty()) {
                        System.out.println("\nNo puedes pagar porque el carrito está vacío.");
                        System.out.println("Presione ENTER para volver al menú...");
                        sc.nextLine(); sc.nextLine();
                        break;
                    }

                    double totalFinal = 0;
                    System.out.println("\n=== TICKET DE COMPRA ===");
                    for (DemoProducto p : carrito) {
                        System.out.println(p.getNombre() + " - $" + p.getPrecio());
                        totalFinal += p.getPrecio();
                    }
                    System.out.println("TOTAL A PAGAR: $" + totalFinal);
                    System.out.println("¡Gracias por tu compra!");
                    return;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 4);
    }
}
