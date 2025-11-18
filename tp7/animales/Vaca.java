package tp7.animales;

/**
 * Vaca sobrescribe hacerSonido().
 */
public class Vaca extends Animal {
    public Vaca(String nombre) { super(nombre); }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: Muuh!");
    }
}
