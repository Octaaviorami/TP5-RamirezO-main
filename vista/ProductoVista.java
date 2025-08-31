package resol.RamirezO.vista;

import java.util.List;
import java.util.Scanner;
import resol.RamirezO.modelo.Producto;

public class ProductoVista {
    private Scanner sc = new Scanner(System.in);

    public void mostrarProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos para mostrar.");
        } else {
            for (Producto p : productos) {
                System.out.println("ID: " + p.getId() + ", Nombre: " + p.getNombre() + ", Precio: " + p.getPrecioUnidad() + ", Stock: " + p.getUnidadesEnExistencia() + ", Nivel Pedido: " + p.getNivelNuevoPedido() + ", Suspendido: " + (p.getSuspendido() == 0 ? "No" : "Sí"));
            }
        }
    }

    public Producto pedirDatosProducto() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio unidad: ");
        double precio = Double.parseDouble(sc.nextLine());
        System.out.print("Unidades en existencia: ");
        int stock = Integer.parseInt(sc.nextLine());
        System.out.print("Nivel nuevo pedido: ");
        int nivel = Integer.parseInt(sc.nextLine());
        System.out.print("Suspendido (0=No, 1=Sí): ");
        int suspendido = Integer.parseInt(sc.nextLine());
        return new Producto(0, nombre, precio, stock, nivel, suspendido);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
