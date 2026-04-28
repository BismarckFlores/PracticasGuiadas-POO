package Caso1;

public class Tienda {
    String nombre;

    public Tienda(String nombre) {
        this.nombre = nombre;
    }

    public void procesarPedido(Cliente cliente, String producto, int cantidad) {
        Pedido pedido = new Pedido(cliente, this, producto, cantidad);
        System.out.println("Pedido procesado correctamente");
        pedido.mostrarDetalle();
    }
}
