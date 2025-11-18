package tp7.animales;

/**
 * Clase base Animal con comportamientos por defecto.
 */
public class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre(){ return nombre; }

    public void hacerSonido() {
        System.out.println(nombre + " hace un sonido genérico.");
    }

    public void describirAnimal() {
        System.out.println("Animal: " + nombre);
    }
}
