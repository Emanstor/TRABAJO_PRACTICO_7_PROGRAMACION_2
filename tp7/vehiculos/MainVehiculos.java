package tp7.vehiculos;

/**
 * Main de prueba para la Kata de Vehículos.
 * Instancia un Auto y muestra su información.
 */
public class MainVehiculos {
    public static void main(String[] args) {
        Auto miAuto = new Auto("Toyota", "Corolla", 4);
        System.out.println("=== KATA 1: Vehículos y herencia básica ===");
        miAuto.mostrarInfo();
    }
}
