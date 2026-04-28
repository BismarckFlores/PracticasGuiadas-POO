package Caso2;

import Caso2.modelo.Empleado;

import javax.swing.*;
import java.util.List;

import java.util.ArrayList;

class Empresa {
    String nombreEmpresa;
    List<Empleado> listaEmpleados = new ArrayList<>();

    public Empresa(String nombre) {
        this.nombreEmpresa = nombre;
        // EMPLEADOS PRE-CARGADOS (QUEMADOS)
        listaEmpleados.add(new Empleado(101, "Luis Gomez", 500.0));
        listaEmpleados.add(new Empleado(102, "Ana Perez", 350.0));
        listaEmpleados.add(new Empleado(103, "Carlos Ruiz", 420.0));
    }

    public void registrar(Empleado emp) {
        listaEmpleados.add(emp);
    }

    public boolean despedir(int id) {
        return listaEmpleados.removeIf(e -> e.getId() == id);
    }

    public Empleado buscarEmpleado(int id) {
        for (Empleado e : listaEmpleados) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public String obtenerPlantillaFormateada() {
        if (listaEmpleados.isEmpty()) return "No hay empleados en la nómina.";

        StringBuilder sb = new StringBuilder();
        sb.append("LISTA ACTUAL DE EMPLEADOS - ").append(nombreEmpresa).append("\n");
        sb.append("============================================================\n");
        sb.append(String.format("%-5s | %-15s | %-10s | %-5s\n", "ID", "NOMBRE", "NETO", "DESC."));
        sb.append("------------------------------------------------------------\n");
        for (Empleado e : listaEmpleados) {
            sb.append(e.obtenerResumen()).append("\n");
        }
        return sb.toString();
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }
}