package fors;

public class ejercicio4 {
    int cantidad;
    int[] numeros;

    public ejercicio4(int dato_cantidad, int[] dato_numeros) {
        this.cantidad = dato_cantidad;
        this.numeros = dato_numeros;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int[] getNumeros() {
        return numeros;
    }

    public void setNumeros(int[] numeros) {
        this.numeros = numeros;
    }

    public String sumarNumeros() {
        int suma = 0;
        int validos = 0;

        for (int i = 0; i < this.cantidad; i++) {
            // Validamos que el numero no sea negativo
            if (this.numeros[i] >= 0) {
                suma += this.numeros[i];
                validos++;
            } else {
                System.out.println("Omitiendo el numero " + this.numeros[i] + " por no ser valido (es negativo).");
            }
        }

        String resultado = "Se sumaron " + validos + " numeros validos. \nLa suma total es: " + suma;

        if (validos > 0) {
            double promedio = (double) suma / validos;
            String paridad = (suma % 2 == 0) ? "par" : "impar";
            resultado += "\nEl promedio de los numeros validos es: " + promedio;
            resultado += "\nLa suma total es un numero " + paridad;
        }

        return resultado;
    }
}
