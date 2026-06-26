package While;

public class ejercicio2 {
    private String producto;
    private double precio;
    private int cantidad;
    private static final int CANTIDAD_DESCUENTO = 10;
    private static final double DESCUENTO = 0.10;

    public ejercicio2(String producto, double precio, int cantidad) {
        this.producto = producto;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }


    public double calcularTotal() {
        double total = precio * cantidad;
        if (cantidad >= CANTIDAD_DESCUENTO) {
            total -= total * DESCUENTO;
        }
        return total;
    }

    public String mostrarProducto() {
        String linea = producto + " x" + cantidad + " = $" + calcularTotal();
        if (cantidad >= CANTIDAD_DESCUENTO) {
            linea += " (incluye " + (int) (DESCUENTO * 100) + "% de descuento por mayor cantidad)";
        }
        return linea;
    }
}
