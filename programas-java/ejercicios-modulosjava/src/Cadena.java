//ejercicio10
public class Cadena {
    private String texto;
    private String id;
    private int max;

    public Cadena(String texto, String id, int max) {
        this.texto = texto;
        this.id = id;
        this.max = max;
    }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getMax() { return max; }
    public void setMax(int max) { this.max = max; }

    // Comportamiento 1
    public String agregarPrefijo(String prefijo) {
        return prefijo + texto;
    }

    // Comportamiento 2
    public int contarEspacios() {
        int c = 0;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == ' ') c++;
        }
        return c;
    }
}

