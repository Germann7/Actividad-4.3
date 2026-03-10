package service;

import strategy.PagoStrategy;

public class Pago {

    public void pagar(double cantidad, PagoStrategy estrategia) {
        estrategia.pagar(cantidad);
    }

}