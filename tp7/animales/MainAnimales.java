package tp7.animales;

/**
 * Main de prueba para la Kata de Animales y comportamiento sobrescrito.
 * Crea una lista de animales y muestra sus sonidos con polimorfismo.
 */
public class MainAnimales {
    public static void main(String[] args) {
        Animal[] animales = new Animal[] {
            new Perro("Rex"),
            new Gato("Pelusa"),
            new Vaca("Lola")
        };

        System.out.println("=== KATA 4: Animales y comportamiento sobrescrito ===");
        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido(); // polimorfismo en acción
            System.out.println("---");
        }
    }
}
