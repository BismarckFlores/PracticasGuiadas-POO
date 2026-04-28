package Caso1;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ana");
        Tienda tienda = new Tienda("Pulperia Jardin");

        cliente.realizarPedido(tienda, "Coca Cola Lata", 2);
    }
}
