package Switch;

public class ejercicio3 {
    int edad = 0;

    public ejercicio3(int dato_edad) {
        this.edad = dato_edad;
    }

    public void recomendar_pelicula() {
        if (this.edad < 0) {
            System.out.println("La edad ingresada no es valida");
            return;
        }

        int rango;
        if (this.edad < 3) {
            rango = 0;
        } else if (this.edad < 7) {
            rango = 1;
        } else if (this.edad <= 12) {
            rango = 2;
        } else if (this.edad <= 17) {
            rango = 3;
        } else if (this.edad <= 30) {
            rango = 4;
        } else if (this.edad <= 60) {
            rango = 5;
        } else {
            rango = 6;
        }

        switch (rango) {
            case 0:
                System.out.println("Recomendacion: Peliculas infantiles cortas y con colores llamativos");
                break;
            case 1:
                System.out.println("Recomendacion: Peliculas animadas y educativas");
                break;
            case 2:
                System.out.println("Recomendacion: Aventuras familiares y animacion para preadolescentes");
                break;
            case 3:
                System.out.println("Recomendacion: Peliculas familiares, aventuras y comedias");
                break;
            case 4:
                System.out.println("Recomendacion: Peliculas de accion, drama y ciencia ficcion");
                break;
            case 5:
                System.out.println("Recomendacion: Dramas, comedias y documentales");
                break;
            default:
                System.out.println("Recomendacion: Peliculas clasicas y dramas");
                break;
        }
    }
}
