package DoWhiles;

public class ejercicio4 {
    private double nota;

    public ejercicio4(double nota) {
        this.nota = nota;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }


    public String verificarNota() {
        if (nota < 0 || nota > 50) {
            return "Error: la nota debe estar entre 0 y 50";
        } else if (nota >= 45) {
            return "Excelente con " + nota;
        } else if (nota >= 35) {
            return "Bueno con " + nota;
        } else if (nota >= 30) {
            return "Aprobado con " + nota;
        } else {
            return "Reprobado con " + nota;
        }
    }
}
