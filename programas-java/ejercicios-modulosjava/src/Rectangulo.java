//ejercico3
public class Rectangulo {
    private double base;
    private double altura;
    private String etiqueta;

    public Rectangulo(double base, double altura, String etiqueta) {
        this.base = base;
        this.altura = altura;
        this.etiqueta = etiqueta;
    }

    public double getBase() { return base; }
    public void setBase(double base) { this.base = base; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public String getEtiqueta() { return etiqueta; }
    public void setEtiqueta(String etiqueta) { this.etiqueta = etiqueta; }

    // Comportamiento 1
    public double area() {
        return base * altura;
    }

    // Comportamiento 2
    public double perimetro() {
        return 2 * (base + altura);
    }
}
