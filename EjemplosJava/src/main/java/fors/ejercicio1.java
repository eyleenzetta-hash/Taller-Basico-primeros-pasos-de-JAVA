package fors;

public class ejercicio1 {
    int cantidad;
    String[] placas;
    String[] horas;


    public ejercicio1(int dato_cantidad, String[] dato_placas, String[] dato_horas) {
        this.cantidad = dato_cantidad;
        this.placas = dato_placas;
        this.horas = dato_horas;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String[] getPlacas() {
        return placas;
    }

    public void setPlacas(String[] placas) {
        this.placas = placas;
    }

    public String[] getHoras() {
        return horas;
    }

    public void setHoras(String[] horas) {
        this.horas = horas;
    }


    public String mostrarResumen() {
        String acumulador = "--- Resumen de Vehiculos Registrados ---\n";
        int registrosValidos = 0;

        for (int i = 0; i < this.cantidad; i++) {
            String placa = (this.placas[i] == null || this.placas[i].trim().isEmpty()) ? "SIN PLACA" : this.placas[i];
            String hora = (this.horas[i] == null || this.horas[i].trim().isEmpty()) ? "SIN REGISTRAR" : this.horas[i];

            acumulador += "Vehiculo " + (i + 1) + " | Placa: " + placa + " | Hora de ingreso: " + hora + "\n";

            if (!placa.equals("SIN PLACA") && !hora.equals("SIN REGISTRAR")) {
                registrosValidos++;
            }
        }

        acumulador += "Total de vehiculos registrados correctamente: " + registrosValidos + " de " + this.cantidad;

        return acumulador;
    }
}
