package While;

public class ejercicio5 {
    private int numero;

    public ejercicio5(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String cuentaRegresiva() {
        if (numero < 0) {
            return "Error: el numero debe ser mayor o igual a 0";
        }

        String resultado = "";
        int n = numero;
        int mitad = numero / 2;
        while (n >= 0) {
            resultado += n;
            if (n == mitad && numero > 1) {
                resultado += "(mitad de camino) ";
            } else {
                resultado += " ";
            }
            n--;
        }
        return resultado + "Despegue! Tiempo cumplido";
    }
}
