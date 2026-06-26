package Switch;

public class ejercicio2 {
    double peso = 0;
    double altura = 0;

    public ejercicio2(double dato_peso, double dato_altura) {
        this.peso = dato_peso;
        this.altura = dato_altura;
    }

    public void calcular_imc() {
        if (this.peso <= 0 || this.altura <= 0) {
            System.out.println("El peso y la altura deben ser valores positivos");
            return;
        }

        double imc = this.peso / (this.altura * this.altura);
        System.out.println("Su IMC es de: " + imc);

        int categoria;
        if (imc < 18.5) {
            categoria = 1;
        } else if (imc <= 24.9) {
            categoria = 2;
        } else if (imc <= 29.9) {
            categoria = 3;
        } else if (imc <= 39.9) {
            categoria = 4;
        } else {
            categoria = 5;
        }

        switch (categoria) {
            case 1:
                System.out.println("Categoria: Bajo peso");
                System.out.println("Recomendacion: aumentar el consumo calorico y consultar un nutricionista");
                break;
            case 2:
                System.out.println("Categoria: Peso normal");
                System.out.println("Recomendacion: mantener habitos alimenticios saludables");
                break;
            case 3:
                System.out.println("Categoria: Sobrepeso");
                System.out.println("Recomendacion: aumentar la actividad fisica y cuidar la dieta");
                break;
            case 4:
                System.out.println("Categoria: Obesidad");
                System.out.println("Recomendacion: consultar un medico para un plan de control de peso");
                break;
            default:
                System.out.println("Categoria: Obesidad severa");
                System.out.println("Recomendacion: atencion medica prioritaria");
                break;
        }
    }
}
