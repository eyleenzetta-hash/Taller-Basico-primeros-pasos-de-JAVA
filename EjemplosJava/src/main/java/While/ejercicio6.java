package While;

public class ejercicio6 {
    private int numeroSecreto;
    private int intentos = 0;

    public ejercicio6(int numeroSecreto) {
        this.numeroSecreto = numeroSecreto;
    }

    public int getNumeroSecreto() {
        return numeroSecreto;
    }

    public void setNumeroSecreto(int numeroSecreto) {
        this.numeroSecreto = numeroSecreto;
    }

    public int getIntentos() {
        return intentos;
    }

    public String verificarIntento(int intento) {
        intentos++;
        int diferencia = Math.abs(intento - numeroSecreto);

        if (intento < numeroSecreto) {
            String pista = diferencia <= 5 ? " (estas muy cerca)" : "";
            return "El numero es mayor" + pista + ". Intento numero " + intentos;
        } else if (intento > numeroSecreto) {
            String pista = diferencia <= 5 ? " (estas muy cerca)" : "";
            return "El numero es menor" + pista + ". Intento numero " + intentos;
        } else {
            return "Correcto Adivinaste el numero en " + intentos + " intentos";
        }
    }
}
