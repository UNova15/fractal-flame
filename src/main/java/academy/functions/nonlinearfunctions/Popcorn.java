package academy.functions.nonlinearfunctions;

import static java.lang.Math.*;

import java.util.Map;

public class Popcorn extends AbstractFunction {

    public Popcorn(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {

        double newX = x + functionArgs.get("c") * sin(tan(3 * y));
        double newY = y + functionArgs.get("f") * sin(tan(3 * x));

        return new Double[] {newX, newY};
    }
}
