package kata3;

import java.util.ArrayList;
import java.util.List;

public class MainKata3 {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta("Ana", 250000));
        empleados.add(new EmpleadoTeamporal("Luis", 120, 2000));

        for (Empleado e : empleados) {
            double sueldo = e.calcularSueldo();
            String tipo = (e instanceof EmpleadoPlanta) ? "Planta" :
                          (e instanceof EmpleadoTeamporal) ? "Temporal" : "Desconocido";
            System.out.println(e.getNombre() + " (" + tipo + ") - Sueldo: " + sueldo);
        }
    }
}