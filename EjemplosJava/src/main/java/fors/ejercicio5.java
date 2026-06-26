package fors;

public class ejercicio5 {
    int cantidad;
    String[] productos;
    double[] precios;
    int[] cantidades;

    public ejercicio5(int dato_cantidad, String[] dato_productos, double[] dato_precios, int[] dato_cantidades) {
        this.cantidad = dato_cantidad;
        this.productos = dato_productos;
        this.precios = dato_precios;
        this.cantidades = dato_cantidades;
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

    public int[] getCantidades() {
        return cantidades;
    }

    public void setCantidades(int[] cantidades) {
        this.cantidades = cantidades;
    }

    public String mostrarVentas() {
        String reporte = "--- Reporte Final de Ventas ---\n";
        double totalGeneral = 0;
        double mejorSubtotal = -1;
        String productoTop = "";

        for (int i = 0; i < this.cantidad; i++) {
            if (this.precios[i] < 0 || this.cantidades[i] < 0) {
                reporte += "Producto: " + this.productos[i] + " | datos invalidos, omitido del reporte\n";
                continue;
            }

            double subtotal = this.precios[i] * this.cantidades[i];
            reporte += "Producto: " + this.productos[i] + " | Cantidad: " + this.cantidades[i] + " | Subtotal: $" + subtotal + "\n";
            totalGeneral += subtotal; // Sumamos al total acumulado

            if (subtotal > mejorSubtotal) {
                mejorSubtotal = subtotal;
                productoTop = this.productos[i];
            }
        }

        reporte += "==============================\n";
        reporte += "Total General Recaudado: $" + totalGeneral;
        if (!productoTop.isEmpty()) {
            reporte += "\nProducto mas vendido (por subtotal): " + productoTop + " con $" + mejorSubtotal;
        }

        return reporte;
    }
}
