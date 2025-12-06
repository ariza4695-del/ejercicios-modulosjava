//ejercicio6
public class Empleado {
    private String clave;
    private double salario;
    private double impuesto;

    public Empleado(String clave, double salario, double impuesto) {
        this.clave = clave;
        this.salario = salario;
        this.impuesto = impuesto;
    }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) { this.impuesto = impuesto; }

    // Comportamiento 1
    public double salarioNeto() {
        return salario - (salario * impuesto);
    }

    // Comportamiento 2
    public void aumentar(double porcentaje) {
        salario += salario * (porcentaje / 100);
    }
}
