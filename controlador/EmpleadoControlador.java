package resol.RamirezO.controlador;

import java.time.LocalDate;
import java.util.*;
import resol.RamirezO.modelo.Empleado;
import resol.RamirezO.vista.EmpleadoVista;

public class EmpleadoControlador {
    private List<Empleado> empleados = new ArrayList<>();
    private EmpleadoVista vista = new EmpleadoVista();

    public void listarEmpleadosConBonos() {
        vista.mostrarEmpleados(empleados);
    }

    public void agregarEmpleado() {
        Empleado e = vista.pedirDatosEmpleado();
        try {
            if (e.getEdad() < 16) throw new ReglaNegocioException("El empleado debe tener al menos 16 años");
            if (e.getFechaContratacion().isAfter(LocalDate.now())) throw new ReglaNegocioException("La fecha de contratación no puede ser futura");
            empleados.add(e);
            vista.mostrarMensaje("Empleado agregado correctamente.");
        } catch (ReglaNegocioException ex) {
            vista.mostrarMensaje("Error: " + ex.getMessage());
        }
    }

    public void reporteCumpleanios() {
        int mesActual = LocalDate.now().getMonthValue();
        List<Empleado> cumple = new ArrayList<>();
        for (Empleado e : empleados) {
            if (e.getFechaNacimiento().getMonthValue() == mesActual) cumple.add(e);
        }
        vista.mostrarEmpleados(cumple);
    }
}
