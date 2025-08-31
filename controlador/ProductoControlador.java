package resol.RamirezO.controlador;

import java.util.*;
import resol.RamirezO.modelo.Producto;
import resol.RamirezO.vista.ProductoVista;

public class ProductoControlador {
    private List<Producto> productos = new ArrayList<>();
    private ProductoVista vista = new ProductoVista();

    public void listarDisponibles() {
        List<Producto> disponibles = new ArrayList<>();
        for (Producto p : productos) {
            if (p.estaDisponible()) disponibles.add(p);
        }
        vista.mostrarProductos(disponibles);
    }

    public void listarReponer() {
        List<Producto> reponer = new ArrayList<>();
        for (Producto p : productos) {
            if (p.estaDisponible() && p.necesitaReposicion()) reponer.add(p);
        }
        vista.mostrarProductos(reponer);
    }

    public void agregarProducto() {
        Producto p = vista.pedirDatosProducto();
        try {
            if (p.getPrecioUnidad() <= 0) throw new ReglaNegocioException("El precio debe ser mayor a 0");
            if (p.getUnidadesEnExistencia() < 0) throw new ReglaNegocioException("Unidades en existencia no puede ser negativo");
            productos.add(p);
            vista.mostrarMensaje("Producto agregado correctamente.");
        } catch (ReglaNegocioException e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }
    }
}
