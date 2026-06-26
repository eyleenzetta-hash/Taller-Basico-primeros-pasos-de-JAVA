
package Ifelse;


public class ejercicio3 {
    int temperatura = 0;

    public ejercicio3(int dato_temperatura) {
        this.temperatura = dato_temperatura;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }

    public void sensor() {
        if (this.temperatura < 0) {
            System.out.println("Alerta: temperatura bajo cero, riesgo de congelamiento");
        } else if (this.temperatura < 18) {
            System.out.println("La temperatura esta fria, fuera del rango deseado");
        } else if (this.temperatura <= 25) {
            System.out.println("La temperatura es adecuada");
        } else if (this.temperatura <= 35) {
            System.out.println("La temperatura esta caliente, fuera del rango deseado");
        } else {
            System.out.println("Alerta: temperatura critica, riesgo de sobrecalentamiento");
        }
    }

}
