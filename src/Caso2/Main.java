package Caso2;

import Caso2.modelo.Empleado;

import javax.swing.*;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String nombreE = JOptionPane.showInputDialog("Nombre de la Empresa:");
        if (nombreE == null || nombreE.isEmpty()) nombreE = "Corporación X";

        Empresa miEmpresa = new Empresa(nombreE);

        // Opciones del menú (Botones)
        String[] opciones = {
                "Registrar",
                "Despedir",
                "Ver Ficha",
                "Lista Actual",
                "Salir"
        };

        while (true) {
            // Generamos el menú con BOTONES
            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Panel de Control - " + miEmpresa.getNombreEmpresa(),
                    "Menú Principal",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            // Si cierra la ventana o presiona Salir
            if (seleccion == 4 || seleccion == -1) break;

            switch (seleccion) {
                case 0: // Registrar
                    try {
                        int id = Integer.parseInt(JOptionPane.showInputDialog("ID:"));
                        String nom = JOptionPane.showInputDialog("Nombre:");
                        double sal = Double.parseDouble(JOptionPane.showInputDialog("Salario:"));
                        miEmpresa.getListaEmpleados().add(new Empleado(id, nom, sal));
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error en los datos.");
                    }
                    break;

                case 1: // Despedir
                    try {
                        int idBaja = Integer.parseInt(JOptionPane.showInputDialog("ID a eliminar:"));
                        boolean eliminado = miEmpresa.getListaEmpleados().removeIf(e -> e.getId() == idBaja);
                        JOptionPane.showMessageDialog(null, eliminado ? "Empleado fuera." : "No encontrado.");
                    } catch (Exception e) { }
                    break;

                case 2: // Ver Ficha Individual
                    try {
                        int idBusca = Integer.parseInt(JOptionPane.showInputDialog("ID a consultar:"));
                        Empleado encontrado = null;
                        for (Empleado e : miEmpresa.getListaEmpleados()) {
                            if (e.getId() == idBusca) { encontrado = e; break; }
                        }
                        if (encontrado != null) {
                            String info = "Nombre: " + encontrado.getNombre() +
                                    "\nNeto: $" + encontrado.calcularSalarioTotal() +
                                    "\nDescuento: " + (encontrado.aplicaDescuento() ? "Sí" : "No");
                            JOptionPane.showMessageDialog(null, info);
                        } else {
                            JOptionPane.showMessageDialog(null, "No existe.");
                        }
                    } catch (Exception e) { }
                    break;

                case 3: // Ver Lista Actual
                    StringBuilder lista = new StringBuilder("Empleados en " + miEmpresa.getNombreEmpresa() + ":\n\n");
                    List<Empleado> listaEmpleados = miEmpresa.getListaEmpleados();
                    listaEmpleados.sort(Comparator.comparingInt(Empleado::getId));
                    for (Empleado e : listaEmpleados) {
                        lista.append(e.obtenerResumen()).append("\n");
                    }
                    JTextArea area = new JTextArea(lista.toString());
                    JOptionPane.showMessageDialog(null, new JScrollPane(area));
                    break;
            }
        }
    }
}
