package Caso2.modelo;

public class Empleado {
    int  id;
    String nombre;
    double salarioBase;

    public Empleado(int id, String nombre, double salarioBase) {
        this.id = id;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }
    public double calcularBono() {
        return salarioBase * 0.10;
    }

    public double calcularSalarioTotal() {
        return salarioBase + calcularBono();
    }

    public boolean aplicaDescuento() {
        return salarioBase > 400;
    }

    public String obtenerResumen() {
        return String.format("ID: %d | Nombre: %s | Total: $%.2f", id, nombre, calcularSalarioTotal());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
}