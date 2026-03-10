package model;

import java.util.ArrayList;

public class Pedido {
    private Cliente cliente;
    private ArrayList<Producto> lista = new ArrayList<>();

    public void add(Producto p) {
        getLista().add(p);
    }

    public void procesar(PagoStrategy estrategia) {
        double total = calcularTotal();

        total = total - (total * 0.10);
        total = total - (total * 0.20);

        System.out.println("Total: " + total);

        Pago pago = new Pago();
        pago.pagar(total, estrategia);
    }

    private double calcularTotal() {
        double total = 0;
        for (Producto p : getLista()) {
            total += p.getPrecio() * p.getCantidad();
        }
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Producto> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Producto> lista) {
        this.lista = lista;
    }
}