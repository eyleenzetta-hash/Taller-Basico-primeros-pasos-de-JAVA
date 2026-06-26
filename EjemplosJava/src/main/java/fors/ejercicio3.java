package fors;

public class ejercicio3 {
    int cantidad;
    String[] nombres;
    String[] telefonos;

    public ejercicio3(int dato_cantidad, String[] dato_nombres, String[] dato_telefonos) {
        this.cantidad = dato_cantidad;
        this.nombres = dato_nombres;
        this.telefonos = dato_telefonos;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String[] getNombres() {
        return nombres;
    }

    public void setNombres(String[] nombres) {
        this.nombres = nombres;
    }

    public String[] getTelefonos() {
        return telefonos;
    }

    public void setTelefonos(String[] telefonos) {
        this.telefonos = telefonos;
    }

    public String mostrarContactos() {
        String agenda = "--- Lista de Contactos Guardados ---\n";

        for (int i = 0; i < this.cantidad; i++) {
            String telefono = this.telefonos[i] == null ? "" : this.telefonos[i].trim();
            boolean telefonoValido = telefono.matches("\\d{10}");

            agenda += "Contacto " + (i + 1) + ": " + this.nombres[i] + " - Celular: " + telefono;
            if (!telefonoValido) {
                agenda += " (numero invalido, debe tener 10 digitos)";
            }
            agenda += "\n";
        }

        return agenda;
    }
}
