package resol.RamirezO.modelo;

import java.time.LocalDate;
import java.time.Period;

public class Empleado {
    private int id;
    private String nombre;
    private LocalDate fechaNacimiento;
    private LocalDate fechaContratacion;

    public Empleado() {}

    public Empleado(int id, String nombre, LocalDate fechaNacimiento, LocalDate fechaContratacion) {
        this.id = id;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaContratacion = fechaContratacion;
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public LocalDate getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(LocalDate fechaContratacion) { this.fechaContratacion = fechaContratacion; }

    public int getAntiguedad() {
        return Period.between(fechaContratacion, LocalDate.now()).getYears();
    }

    public double getBonoPorAntiguedad() {
        int antiguedad = getAntiguedad();
        if (antiguedad <= 1) return 0.0;
        if (antiguedad <= 4) return 0.05;
        if (antiguedad <= 9) return 0.10;
        return 0.15;
    }

    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
}
