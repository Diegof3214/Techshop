public class DemoProducto {
    private String id;
    private String nombre;
    private double precio;
    private int stock;

    public DemoProducto(String id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void reducirStock() {
        if (stock > 0) stock--;
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " ($" + precio + ") Stock: " + stock;
    }
}

