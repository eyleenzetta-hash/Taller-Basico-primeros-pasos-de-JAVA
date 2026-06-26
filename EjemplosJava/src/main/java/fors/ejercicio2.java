package fors;

public class ejercicio2 {
    int cantidad;
    String[] productos;
    double[] precios;
    private static final double UMBRAL_DESCUENTO = 100000;
    private static final double DESCUENTO = 0.05;

    public ejercicio2(int dato_cantidad, String[] dato_productos, double[] dato_precios) {
        this.cantidad = dato_cantidad;
        this.productos = dato_productos;
        this.precios = dato_precios;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String[] getProductos() {
        return productos;
    }

    public void setProductos(String[] productos) {
        this.productos = productos;
    }

    public double[] getPrecios() {
        return precios;
    }

    public void setPrecios(double[] precios) {
        this.precios = precios;
    }

    public String mostrarCompra() {
        String recibo = "--- Lista del Carrito ---\n";
        double total = 0;

        for (int i = 0; i < this.cantidad; i++) {
            if (this.precios[i] <= 0) {
                recibo += "- " + this.productos[i] + " : precio invalido, omitido del total\n";
                continue;
            }
            recibo += "- " + this.productos[i] + " : $" + this.precios[i] + "\n";
            total += this.precios[i]; // Acumulador de precios
        }

        recibo += "-------------------------\n";

        if (total >= UMBRAL_DESCUENTO) {
            double descuento = total * DESCUENTO;
            double totalConDescuento = total - descuento;
            recibo += "Subtotal: $" + total + "\n";
            recibo += "Descuento por compra mayor a $" + UMBRAL_DESCUENTO + " (" + (int) (DESCUENTO * 100) + "%): -$" + descuento + "\n";
            recibo += "Total de la compra: $" + totalConDescuento;
        } else {
            recibo += "Total de la compra: $" + total;
        }

        return recibo;
    }
}
