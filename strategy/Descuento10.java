package strategy;

public class Descuento10 implements DescuentoStrategy {

    public double aplicar(double total) {
        return total - (total * 0.10);
    }

}