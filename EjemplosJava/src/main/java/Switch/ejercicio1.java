package Switch;

public class ejercicio1 {
    String tipo = "";
    int cantidad = 0;

    public ejercicio1(String dato_tipo, int dato_cantidad) {
        this.tipo = dato_tipo;
        this.cantidad = dato_cantidad;
    }

    public void calcular_total() {
        if (this.cantidad <= 0) {
            System.out.println("La cantidad de unidades debe ser un numero positivo");
            return;
        }

        int precioBase = 0;
        double descuento = 0;
        boolean tipoValido = true;

        switch (this.tipo) {
            case "A":
                precioBase = 10000;
                descuento = 0.10;
                break;
            case "V":
                precioBase = 20000;
                descuento = 0.05;
                break;
            case "E":
                precioBase = 50000;
                descuento = 0.0;
                break;
            default:
                tipoValido = false;
                System.out.println("Tipo de producto no valido, use A, V o E");
                break;
        }

        if (!tipoValido) {
            return;
        }

        // Descuento adicional por compras al por mayor
        double descuentoVolumen = 0;
        if (this.cantidad >= 50) {
            descuentoVolumen = 0.08;
        } else if (this.cantidad >= 20) {
            descuentoVolumen = 0.04;
        }

        double descuentoTotal = descuento + descuentoVolumen;
        double costoSinDescuento = precioBase * this.cantidad;
        double costoFinal = costoSinDescuento - (costoSinDescuento * descuentoTotal);

        System.out.println("Costo sin descuento: " + costoSinDescuento);
        if (descuentoVolumen > 0) {
            System.out.println("Descuento por volumen aplicado: " + (descuentoVolumen * 100) + "%");
        }
        System.out.println("Costo total con descuento: " + costoFinal);
    }
}
