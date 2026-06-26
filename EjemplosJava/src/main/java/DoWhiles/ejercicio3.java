package DoWhiles;

public class ejercicio3 {
    private double temperatura;

    public ejercicio3(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }



    public String verificar() {
        if (temperatura >= 18 && temperatura <= 25) {
            return "Temperatura adecuada: " + temperatura + "°C";
        } else if (temperatura < 0) {
            return "ALERTA CRITICA: temperatura bajo cero (" + temperatura + "°C), ingrese nuevamente";
        } else if (temperatura > 40) {
            return "ALERTA CRITICA: temperatura extremadamente alta (" + temperatura + "°C), ingrese nuevamente";
        } else {
            return "ALERTA: temperatura fuera de rango (" + temperatura + "°C), ingrese nuevamente";
        }
    }
}
