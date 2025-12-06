//ejercicio1
public class Libro {
    private String id;
    private String autor;
    private boolean disponible;

    public Libro(String id, String autor, boolean disponible) {
        this.id = id;
        this.autor = autor;
        this.disponible = disponible;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    // Comportamiento 1
    public void reservar() {
        if (disponible) {
            disponible = false;
        }
    }

    // Comportamiento 2
    public boolean aptoParaPrestamo(int antiguedad) {
        return antiguedad > 5 && disponible;
    }
}
