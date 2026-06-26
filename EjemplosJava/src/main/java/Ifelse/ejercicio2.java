
package Ifelse;

public class ejercicio2 {
    int peso = 0;
    int piso = 0;
    private static final int PESO_MAXIMO = 500;
    private static final int PISO_MAXIMO = 10;

    public ejercicio2(int dato_peso, int dato_piso) {
        this.peso = dato_peso;
        this.piso = dato_piso;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public void ascensor() {
        if (this.peso <= 0) {
            System.out.println("El peso ingresado no es valido");
        } else if (this.peso > PESO_MAXIMO && this.piso > PISO_MAXIMO) {
            System.out.println("El ascensor esta sobrecargado y el piso no existe");
        } else if (this.peso > PESO_MAXIMO && this.piso <= PISO_MAXIMO) {
            System.out.println("El ascensor esta sobrecargado");
        } else if (this.peso <= PESO_MAXIMO && this.piso > PISO_MAXIMO) {
            System.out.println("No existe ese piso, inserte piso valido (1-" + PISO_MAXIMO + ")");
        } else if (this.peso > PESO_MAXIMO * 0.8) {
            int restante = PESO_MAXIMO - this.peso;
            System.out.println("El ascensor se dirige al piso deseado, pero esta cerca del limite (quedan " + restante + " kg disponibles)");
        } else {
            System.out.println("El ascensor se dirige al piso deseado");
        }
    }

}
