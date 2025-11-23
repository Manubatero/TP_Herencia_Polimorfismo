package kata3;

public class EmpleadoTeamporal extends Empleado {
    private int horasTrabajadas;
    private double valorHora;

    public EmpleadoTeamporal(String nombre, int horasTrabajadas, double valorHora) {
        super(nombre);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * valorHora;
    }
}