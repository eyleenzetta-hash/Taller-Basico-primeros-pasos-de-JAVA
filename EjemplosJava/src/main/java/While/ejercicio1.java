package While;

public class ejercicio1 {
    private double saldo;
    private double monto;
    private static final double LIMITE_SIN_COMISION = 1000000;
    private static final double COMISION = 0.01;

    public ejercicio1(double saldo, double monto) {
        this.saldo = saldo;
        this.monto = monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }


    public String retirar() {
        if (monto <= 0) {
            return "Error: el monto a retirar debe ser positivo";
        } else if (monto > saldo) {
            return "Error: saldo insuficiente";
        } else {
            double comision = 0;
            if (monto > LIMITE_SIN_COMISION) {
                comision = monto * COMISION;
            }
            saldo -= (monto + comision);
            String mensaje = "Retiro exitoso. Saldo restante: $" + saldo;
            if (comision > 0) {
                mensaje += " (se aplico una comision de $" + comision + " por retiro mayor a $" + LIMITE_SIN_COMISION + ")";
            }
            return mensaje;
        }
    }
}
