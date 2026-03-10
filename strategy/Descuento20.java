package strategy;

public class Descuento20 implements DescuentoStrategy {

    public double aplicar(double total) {
        return total - (total * 0.20);
    }

}