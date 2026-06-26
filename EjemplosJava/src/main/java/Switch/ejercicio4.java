package Switch;

public class ejercicio4 {
    String resultado = "";

    public ejercicio4(String dato_resultado) {
        this.resultado = dato_resultado;
    }

    public void calcular_puntos() {
        String resultadoNormalizado = this.resultado == null ? "" : this.resultado.trim().toLowerCase();
        int puntos;

        switch (resultadoNormalizado) {
            case "ganado":
                puntos = 3;
                System.out.println("Se otorgan 3 puntos al equipo");
                System.out.println("Rendimiento: Victoria, suma puntos importantes en la tabla");
                break;
            case "empatado":
                puntos = 1;
                System.out.println("Se otorga 1 punto a cada equipo");
                System.out.println("Rendimiento: Empate, se mantiene la posicion en la tabla");
                break;
            case "perdido":
                puntos = 0;
                System.out.println("Se otorgan 0 puntos");
                System.out.println("Rendimiento: Derrota, se debe mejorar para el siguiente partido");
                break;
            default:
                puntos = -1;
                System.out.println("Resultado no valido escoge: ganado, perdido o empatado");
                break;
        }

        if (puntos >= 0) {
            System.out.println("Puntos otorgados: " + puntos);
        }
    }
}
