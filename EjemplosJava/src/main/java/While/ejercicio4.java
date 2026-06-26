package While;

public class ejercicio4 {
    private double distancia;
    private double velocidad;

    public ejercicio4(double distancia, double velocidad) {
        this.distancia = distancia;
        this.velocidad = velocidad;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public String calcularTiempo() {
        if (distancia <= 0 || velocidad <= 0) {
            return "Error: la distancia y la velocidad deben ser valores positivos";
        }

        double tiempo = distancia / velocidad;
        String clasificacion;
        if (tiempo < 1) {
            clasificacion = "Viaje corto";
        } else if (tiempo <= 4) {
            clasificacion = "Viaje mediano";
        } else {
            clasificacion = "Viaje largo, considere hacer paradas de descanso";
        }

        return "Tiempo de viaje: " + tiempo + " horas. " + clasificacion;
    }
}
