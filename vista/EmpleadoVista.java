package resol.RamirezO.vista;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import resol.RamirezO.modelo.Empleado;

public class EmpleadoVista {
    private Scanner sc = new Scanner(System.in);

    public void mostrarEmpleados(List<Empleado> empleados) {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados para mostrar.");
        } else {
            for (Empleado e : empleados) {
                System.out.println("ID: " + e.getId() + ", Nombre: " + e.getNombre() + ", Antigüedad: " + e.getAntiguedad() + " años, Bono: " + (e.getBonoPorAntiguedad() * 100) + "%");
            }
        }
    }

    public Empleado pedirDatosEmpleado() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Fecha de nacimiento (YYYY-MM-DD): ");
        LocalDate nacimiento = LocalDate.parse(sc.nextLine());
        System.out.print("Fecha de contratación (YYYY-MM-DD): ");
        LocalDate contratacion = LocalDate.parse(sc.nextLine());
        return new Empleado(0, nombre, nacimiento, contratacion);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
