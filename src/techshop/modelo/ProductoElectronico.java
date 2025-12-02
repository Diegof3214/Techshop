package techshop.modelo;

public class ProductoElectronico extends Producto {

    private int mesesGarantia;
    private static final double IMPUESTO_LUJO = 0.10; // 10% de impuesto para productos electrónicos

    public ProductoElectronico(String id, String nombre, double precioBase, int stock, int mesesGarantia) {
        super(id, nombre, precioBase, stock);
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase + (precioBase * IMPUESTO_LUJO);
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }
}
