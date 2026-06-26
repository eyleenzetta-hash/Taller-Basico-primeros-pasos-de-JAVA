package Switch;

public class ejercicio5 {
    int plato = 0;
    String pago = "";
    private static final double IVA = 0.08;

    public ejercicio5(int dato_plato, String dato_pago) {
        this.plato = dato_plato;
        this.pago = dato_pago;
    }

    public void calcular_pedido() {
        int costoPlato = 0;
        boolean platoValido = true;

        switch (this.plato) {
            case 1:
                costoPlato = 12000;
                break;
            case 2:
                costoPlato = 18000;
                break;
            case 3:
                costoPlato = 15000;
                break;
            default:
                platoValido = false;
                System.out.println("Numero de plato no valido, escoja 1, 2 o 3");
                break;
        }

        if (!platoValido) {
            return;
        }

        double descuento = 0;
        boolean pagoValido = true;
        String pagoNormalizado = this.pago == null ? "" : this.pago.trim().toLowerCase();

        switch (pagoNormalizado) {
            case "efectivo":
                descuento = 0.10;
                break;
            case "tarjeta":
                descuento = 0.05;
                break;
            case "cheque":
                descuento = 0.0;
                break;
            default:
                pagoValido = false;
                System.out.println("Metodo de pago no valido, escoja efectivo, tarjeta o cheque");
                break;
        }

        if (!pagoValido) {
            return;
        }

        double totalDescuento = costoPlato * descuento;
        double subtotal = costoPlato - totalDescuento;
        double valorIva = subtotal * IVA;
        double costoFinal = subtotal + valorIva;

        System.out.println("Costo base: " + costoPlato);
        System.out.println("Descuento aplicado: " + totalDescuento);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("IVA (" + (IVA * 100) + "%): " + valorIva);
        System.out.println("Total a pagar: " + costoFinal);
    }
}
