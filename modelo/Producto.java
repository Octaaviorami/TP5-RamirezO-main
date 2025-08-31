package resol.RamirezO.modelo;

public class Producto {
    private int id;
    private String nombre;
    private double precioUnidad;
    private int unidadesEnExistencia;
    private int nivelNuevoPedido;
    private int suspendido; // 0 = disponible, 1 = no disponible

    public Producto() {}

    public Producto(int id, String nombre, double precioUnidad, int unidadesEnExistencia, int nivelNuevoPedido, int suspendido) {
        this.id = id;
        this.nombre = nombre;
        this.precioUnidad = precioUnidad;
        this.unidadesEnExistencia = unidadesEnExistencia;
        this.nivelNuevoPedido = nivelNuevoPedido;
        this.suspendido = suspendido;
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecioUnidad() { return precioUnidad; }
    public void setPrecioUnidad(double precioUnidad) { this.precioUnidad = precioUnidad; }
    public int getUnidadesEnExistencia() { return unidadesEnExistencia; }
    public void setUnidadesEnExistencia(int unidadesEnExistencia) { this.unidadesEnExistencia = unidadesEnExistencia; }
    public int getNivelNuevoPedido() { return nivelNuevoPedido; }
    public void setNivelNuevoPedido(int nivelNuevoPedido) { this.nivelNuevoPedido = nivelNuevoPedido; }
    public int getSuspendido() { return suspendido; }
    public void setSuspendido(int suspendido) { this.suspendido = suspendido; }

    public boolean necesitaReposicion() {
        return unidadesEnExistencia < nivelNuevoPedido;
    }
    public boolean estaDisponible() {
        return suspendido == 0;
    }
}
