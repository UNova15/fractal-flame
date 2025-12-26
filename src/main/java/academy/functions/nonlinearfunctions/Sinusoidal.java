package academy.functions.nonlinearfunctions;

import java.util.Map;

public class Sinusoidal extends AbstractFunction {

    public Sinusoidal(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {
        double newX = Math.sin(x);
        double newY = Math.sin(y);

        return new Double[] {newX, newY};
    }
}
