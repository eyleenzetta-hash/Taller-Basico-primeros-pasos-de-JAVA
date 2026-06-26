package DoWhiles;


public class ejercicio6 {
    private String producto;
    private double precio;

    public ejercicio6(String producto, double precio) {
        this.producto = producto;
        this.precio = precio;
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


    public String mostrarVenta() {
        if (precio <= 0) {
            return "Error: el precio debe ser positivo | Producto: " + producto;
        }

        String categoria;
        if (precio >= 100000) {
            categoria = "Venta alta";
        } else if (precio >= 30000) {
            categoria = "Venta media";
        } else {
            categoria = "Venta baja";
        }

        return "Producto: " + producto + " | Precio: $" + precio + " | " + categoria;
    }
}
