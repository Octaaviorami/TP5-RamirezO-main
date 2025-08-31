package resol.RamirezO;

import resol.RamirezO.controlador.ProductoControlador;
import resol.RamirezO.controlador.EmpleadoControlador;
import resol.RamirezO.vista.VistaGeneral;

public class Principal {
    public static void main(String[] args) {
        VistaGeneral vista = new VistaGeneral();
        ProductoControlador pc = new ProductoControlador();
        EmpleadoControlador ec = new EmpleadoControlador();

        int opcion;
        do {
            opcion = vista.mostrarMenuPrincipal();
            switch (opcion) {
                case 1 -> {
                    int opEmp = vista.mostrarMenuEmpleados();
                    switch (opEmp) {
                        case 1 -> ec.listarEmpleadosConBonos();
                        case 2 -> ec.agregarEmpleado();
                        case 3 -> ec.reporteCumpleanios();
                    }
                }
                case 2 -> {
                    int opProd = vista.mostrarMenuProductos();
                    switch (opProd) {
                        case 1 -> pc.listarDisponibles();
                        case 2 -> pc.listarReponer();
                        case 3 -> pc.agregarProducto();
                    }
                }
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}
