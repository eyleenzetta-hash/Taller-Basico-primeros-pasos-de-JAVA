package DoWhiles;

public class ejercicio1 {
    private String titulo;
    private String autor;
    private int paginas;

    public ejercicio1(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public String mostrarLibro() {
        if (paginas <= 0) {
            return "Error: el numero de paginas debe ser positivo | Titulo: " + titulo;
        }

        String tamano;
        if (paginas < 100) {
            tamano = "Corto";
        } else if (paginas <= 350) {
            tamano = "Mediano";
        } else {
            tamano = "Largo";
        }

        return "Titulo: " + titulo + " | Autor: " + autor + " | Paginas: " + paginas + " | Tamano: " + tamano;
    }
}
