
package Ifelse;


public class ejercicio1 {

    public int pisoair = 0;
    private static final int PISO_MINIMO = 1;
    private static final int PISO_MAXIMO = 10;

    public ejercicio1(int dato_piso) {
        this.pisoair = dato_piso;
    }

    public int getPisoair() {
        return pisoair;
    }

    public void setPisoair(int pisoair) {
        this.pisoair = pisoair;
    }

    public void verificar_piso() {
        if (this.pisoair < PISO_MINIMO) {
            System.out.println("Piso invalido, debe ser mayor o igual a " + PISO_MINIMO);
        } else if (this.pisoair > PISO_MAXIMO) {
            System.out.println("No existe ese piso, inserte piso valido (" + PISO_MINIMO + "-" + PISO_MAXIMO + ")");
        } else if (this.pisoair == PISO_MINIMO) {
            System.out.println("Ya se encuentra en la planta baja");
        } else {
            int tiempoEstimado = (this.pisoair - 1) * 3;
            System.out.println("Dirigiendose al piso " + this.pisoair + ". Tiempo estimado: " + tiempoEstimado + " segundos");
        }
    }

}
