package Ifelse;


public class ejercicio4 {
    int umbral_alerta = 40;
    int temperatura = 0;

    public ejercicio4(int dato_temperatura) {
        this.temperatura = dato_temperatura;
    }

    public int getUmbral_alerta() {
        return umbral_alerta;
    }

    public void setUmbral_alerta(int umbral_alerta) {
        this.umbral_alerta = umbral_alerta;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }

    public void simular_sensor() {
        int margen = this.umbral_alerta - this.temperatura;

        if (this.temperatura > this.umbral_alerta + 15) {
            System.out.println("CRITICO: la temperatura supera por mucho el umbral permitido, apague el equipo");
        } else if (this.temperatura > this.umbral_alerta) {
            System.out.println("La temperatura ha superado el umbral permitido");
        } else if (margen <= 5) {
            System.out.println("Advertencia: la temperatura esta muy cerca del umbral (faltan " + margen + " grados)");
        } else if (this.temperatura < 0) {
            System.out.println("Alerta: temperatura bajo cero, riesgo de congelamiento del equipo");
        } else if (this.temperatura < 15) {
            System.out.println("La temperatura es baja, fuera del rango esperado de funcionamiento");
        } else {
            System.out.println("La temperatura es normal");
        }
    }


}