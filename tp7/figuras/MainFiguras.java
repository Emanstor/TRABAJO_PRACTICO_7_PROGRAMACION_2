package tp7.figuras;

/**
 * Main de prueba para la Kata de Figuras geométricas.
 * Crea un array de figuras y muestra el área de cada una usando polimorfismo.
 */
public class MainFiguras {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[] {
            new Circulo(2.0),
            new Rectangulo(3.0, 4.0),
            new Circulo(1.5)
        };

        System.out.println("=== KATA 2: Figuras geométricas y métodos abstractos ===");
        for (Figura f : figuras) {
            f.mostrarArea(); // polimorfismo: cada subclase tiene su implementación
        }
    }
}
