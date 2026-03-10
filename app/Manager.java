package app;

import model.Cliente;
import model.Pedido;
import model.Producto;
import strategy.PagoStrategy;
import strategy.PagoTarjeta;

public class Manager {
    public void ejecutar() {
        Cliente c = new Cliente("Ana", "ana@gmail", "123", 70);
        c.setVip(true);
        c.setDinero(2000);

        Producto p1 = new Producto("Camisa", 50, 3, "ROPA");
        Producto p2 = new Producto("TV", 600, 1, "ELECTRO");

        Pedido pedido = new Pedido();
        pedido.setCliente(c);

        pedido.add(p1);
        pedido.add(p2);

        PagoStrategy estrategia = new PagoTarjeta();
        pedido.procesar(estrategia);    }
}