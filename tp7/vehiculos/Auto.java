package tp7.vehiculos;

/**
 * Subclase Auto que extiende Vehiculo.
 * Añade cantidadPuertas y sobrescribe mostrarInfo().
 */
public class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }

    public int getCantidadPuertas() { return cantidadPuertas; }

    @Override
    public void mostrarInfo() {
        // Llamamos al método padre para reutilizar comportamiento
        super.mostrarInfo();
        System.out.println("  Tipo: Auto, Puertas: " + cantidadPuertas);
    }
}
