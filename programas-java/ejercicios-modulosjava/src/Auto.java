//ejercicio5
public class Auto {
    private String marca;
    private int año;
    private int velocidadMax;

    public Auto(String marca, int año, int velocidadMax) {
        this.marca = marca;
        this.año = año;
        this.velocidadMax = velocidadMax;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getAño() { return año; }
    public void setAño(int año) { this.año = año; }

    public int getVelocidadMax() { return velocidadMax; }
    public void setVelocidadMax(int velocidadMax) { this.velocidadMax = velocidadMax; }

    // Comportamiento 1
    public String encender() {
        if (año >= 1990) {
            return "El vehículo encendió correctamente.";
        }
        return "El vehículo es demasiado antiguo.";
    }

    // Comportamiento 2
    public int antiguedad(int añoActual) {
        return añoActual - año;
    }
}
