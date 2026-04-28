package Caso1;

public class Pedido {
    Cliente cliente;
    Tienda tienda;
    String producto;
    int cantidad;

    public Pedido(Cliente cliente, Tienda tienda, String producto, int cantidad) {
        this.cliente = cliente;
        this.tienda = tienda;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public void mostrarDetalle() {
        System.out.println("Cliente: " + cliente.nombre);
        System.out.println("Tienda: " + tienda.nombre);
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad: " + cantidad);
    }
}
