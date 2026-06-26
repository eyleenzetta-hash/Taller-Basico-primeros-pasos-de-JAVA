package DoWhiles;

public class ejercicio5 {
    private String descripcion;
    private String fechaVencimiento;

    public ejercicio5(String descripcion, String fechaVencimiento) {
        this.descripcion = descripcion;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String mostrarTarea() {
        String desc = (descripcion == null || descripcion.trim().isEmpty()) ? "Sin descripcion" : descripcion;
        String fecha = (fechaVencimiento == null || fechaVencimiento.trim().isEmpty()) ? "Sin fecha de vencimiento" : fechaVencimiento;
        return "Tarea: " + desc + " | Vence: " + fecha;
    }
}
