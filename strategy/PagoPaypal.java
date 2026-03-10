package strategy;

public class PagoPaypal implements PagoStrategy {

    @Override
    public void pagar(double cantidad) {
        System.out.println("Pagando con paypal: " + cantidad);
    }

}