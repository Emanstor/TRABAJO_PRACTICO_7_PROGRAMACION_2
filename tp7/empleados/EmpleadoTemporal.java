package tp7.empleados;

/**
 * Empleado temporal que cobra por hora.
 */
public class EmpleadoTemporal extends Empleado {
    private int horasTrabajadas;
    private double valorHora;

    public EmpleadoTemporal(String id, String nombre, int horasTrabajadas, double valorHora) {
        super(id, nombre);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * valorHora;
    }

    public int getHorasTrabajadas() { return horasTrabajadas; }
    public double getValorHora() { return valorHora; }
}
