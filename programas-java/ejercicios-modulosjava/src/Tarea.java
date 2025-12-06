//ejercicio7
public class Tarea {
    private String descripcion;
    private String prioridad;
    private boolean completada;

    public Tarea(String descripcion, String prioridad, boolean completada) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public boolean isCompletada() { return completada; }

    // Comportamiento 1
    public void completar() {
        completada = true;
    }

    // Comportamiento 2
    public boolean esUrgente() {
        return prioridad.equalsIgnoreCase("Alta") && !completada;
    }
}
