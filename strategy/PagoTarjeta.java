package strategy;

public class PagoTarjeta implements PagoStrategy {

    @Override
    public void pagar(double cantidad) {
        System.out.println("Pagando con tarjeta: " + cantidad);
    }

}