package tp7.empleados;

/**
 * Empleado de planta con sueldo fijo mensual.
 */
public class EmpleadoPlanta extends Empleado {
    private double sueldoMensual;

    public EmpleadoPlanta(String id, String nombre, double sueldoMensual) {
        super(id, nombre);
        this.sueldoMensual = sueldoMensual;
    }

    @Override
    public double calcularSueldo() {
        return sueldoMensual;
    }

    public double getSueldoMensual() { return sueldoMensual; }
}
