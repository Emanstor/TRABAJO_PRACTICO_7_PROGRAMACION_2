package tp7.empleados;

/**
 * Clase abstracta Empleado con método calcularSueldo().
 */
public abstract class Empleado {
    private String id;
    private String nombre;

    public Empleado(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId(){ return id; }
    public String getNombre(){ return nombre; }

    // Método abstracto que devuelve el sueldo calculado
    public abstract double calcularSueldo();

    public void mostrarInfo() {
        System.out.println("Empleado { id='" + id + "', nombre='" + nombre + "' } - Sueldo: " + calcularSueldo());
    }
}
