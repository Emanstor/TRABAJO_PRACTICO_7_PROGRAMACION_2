package tp7.empleados;

/**
 * Main de prueba para la Kata de Empleados y polimorfismo.
 * Crea una lista de empleados y utiliza instanceof para clasificarlos.
 */
public class MainEmpleados {
    public static void main(String[] args) {
        Empleado[] empleados = new Empleado[] {
            new EmpleadoPlanta("E001", "Lucía", 120000),
            new EmpleadoTemporal("E002", "Martín", 80, 1500),
            new EmpleadoPlanta("E003", "Sofía", 90000)
        };

        System.out.println("=== KATA 3: Empleados y polimorfismo ===");
        for (Empleado e : empleados) {
            e.mostrarInfo();
            if (e instanceof EmpleadoPlanta) {
                System.out.println("  Tipo: Planta");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("  Tipo: Temporal");
            }
        }
    }
}
