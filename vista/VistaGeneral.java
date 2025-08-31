package resol.RamirezO.vista;

import java.util.Scanner;

public class VistaGeneral {
    Scanner sc = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("---- Menú Principal ----");
        System.out.println("1. Gestión de Empleados");
        System.out.println("2. Gestión de Productos");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
        return sc.nextInt();
    }

    public int mostrarMenuEmpleados() {
        System.out.println("---- Menú Empleados ----");
        System.out.println("1. Listar empleados");
        System.out.println("2. Agregar empleado");
        System.out.println("3. Empleados que cumplen años");
        System.out.print("Seleccione una opción: ");
        return sc.nextInt();
    }

    public int mostrarMenuProductos() {
        System.out.println("=== GESTIÓN DE PRODUCTOS ===");
        System.out.println("1. Listar productos");
        System.out.println("2. Buscar producto por ID");
        System.out.println("3. Agregar producto");
        System.out.println("4. Actualizar producto");
        System.out.println("5. Eliminar producto");
        System.out.println("6. Productos que necesitan reposición");
        System.out.println("7. Productos disponibles para la venta");
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
        return sc.nextInt();
    }
}
