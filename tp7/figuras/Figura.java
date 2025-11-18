package tp7.figuras;

/**
 * Clase abstracta Figura.
 * Define la operación calcularArea() que deben implementar las subclases.
 */
public abstract class Figura {
    private String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    // Método abstracto que obliga a implementar cálculo de área
    public abstract double calcularArea();

    public void mostrarArea() {
        System.out.println(getNombre() + " - Área: " + calcularArea());
    }
}
