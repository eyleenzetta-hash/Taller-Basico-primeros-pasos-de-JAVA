package DoWhiles;

public class ejercicio2 {
    private String opcion;
    private double precio;
    private boolean conDescuento = false;
    private static int totalPedidos = 0;
    private static final int PEDIDOS_PARA_DESCUENTO = 3;
    private static final double DESCUENTO_FIDELIDAD = 0.15;

    public ejercicio2(String opcion) {
        this.opcion = opcion;
        double precioBase;
        if (opcion.equals("1")) {
            precioBase = 8000;
        } else if (opcion.equals("2")) {
            precioBase = 12000;
        } else if (opcion.equals("3")) {
            precioBase = 5000;
        } else {
            precioBase = 0;
        }

        if (precioBase > 0) {
            totalPedidos++;
            if (totalPedidos % PEDIDOS_PARA_DESCUENTO == 0) {
                this.conDescuento = true;
                this.precio = precioBase - (precioBase * DESCUENTO_FIDELIDAD);
            } else {
                this.precio = precioBase;
            }
        } else {
            this.precio = 0;
        }
    }

    public String getOpcion() {
        return opcion;
    }

    public void setOpcion(String opcion) {
        this.opcion = opcion;
    }

    public double getPrecio() { return precio; }

    public static int getTotalPedidos() {
        return totalPedidos;
    }

    public String mostrarPedido() {
        if (precio == 0) return "Opción inválida";
        if (conDescuento) {
            return "Pedido agregado - $" + precio + " (descuento de fidelidad del " + (int) (DESCUENTO_FIDELIDAD * 100) + "% aplicado)";
        }
        return "Pedido agregado - $" + precio;
    }
}
