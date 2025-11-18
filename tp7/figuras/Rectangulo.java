package tp7.figuras;

/**
 * Rectángulo: implementación de Figura.
 */
public class Rectangulo extends Figura {
    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        super("Rectángulo");
        this.ancho = ancho;
        this.alto = alto;
    }

    public double getAncho() { return ancho; }
    public double getAlto() { return alto; }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }
}
