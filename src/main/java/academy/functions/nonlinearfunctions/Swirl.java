package academy.functions.nonlinearfunctions;

import static java.lang.Math.*;

import java.util.Map;

public class Swirl extends AbstractFunction {

    public Swirl(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {
        double r = sqrt(x * x + y * y);

        double newX = x * sin(r * r) - y * cos(r * r);
        double newY = x * cos(r * r) + y * sin(r * r);

        return new Double[] {newX, newY};
    }
}
