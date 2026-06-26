package While;

public class ejercicio3 {
    private int papelDisponible;
    private int paginasImprimir;
    private static final int UMBRAL_PAPEL_BAJO = 10;

    public ejercicio3(int papelDisponible, int paginasImprimir) {
        this.papelDisponible = papelDisponible;
        this.paginasImprimir = paginasImprimir;
    }

    public int getPapelDisponible() {
        return papelDisponible;
    }

    public void setPapelDisponible(int papelDisponible) {
        this.papelDisponible = papelDisponible;
    }

    public int getPaginasImprimir() {
        return paginasImprimir;
    }

    public void setPaginasImprimir(int paginasImprimir) {
        this.paginasImprimir = paginasImprimir;
    }


    public String imprimir() {
        if (paginasImprimir <= 0) {
            return "Error: el numero de paginas a imprimir debe ser positivo";
        } else if (paginasImprimir > papelDisponible) {
            return "Error: papel insuficiente";
        } else {
            papelDisponible -= paginasImprimir;
            String mensaje = "Imprimiendo " + paginasImprimir + " paginas. Papel restante: " + papelDisponible;
            if (papelDisponible > 0 && papelDisponible <= UMBRAL_PAPEL_BAJO) {
                mensaje += ". Advertencia: el papel disponible esta bajo";
            }
            return mensaje;
        }
    }
}
