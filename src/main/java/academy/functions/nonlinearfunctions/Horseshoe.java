package academy.functions.nonlinearfunctions;

import static java.lang.Math.sqrt;

import java.util.Map;

public class Horseshoe extends AbstractFunction {

    public Horseshoe(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {
        double r = sqrt(x * x + y * y);
        double totalMultiplier = 1 / r;

        double newX = totalMultiplier * (x - y) * (x + y);
        double newY = totalMultiplier * 2 * x * y;

        return new Double[] {newX, newY};
    }
}
