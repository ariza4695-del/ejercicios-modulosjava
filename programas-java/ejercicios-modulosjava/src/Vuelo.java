//ejercicio9
public class Vuelo {
    private String codigo;
    private int capacidad;
    private int reservados;

    public Vuelo(String codigo, int capacidad, int reservados) {
        this.codigo = codigo;
        this.capacidad = capacidad;
        this.reservados = reservados;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public int getReservados() { return reservados; }

    // Comportamiento 1
    public boolean reservar() {
        if (reservados < capacidad) {
            reservados++;
            return true;
        }
        return false;
    }

    // Comportamiento 2
    public double porcentajeOcupacion() {
        return (reservados * 100.0) / capacidad;
    }
}
