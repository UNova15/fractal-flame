package academy.functions.nonlinearfunctions;

import academy.functions.FunctionUtils;

import java.util.Map;
import static java.lang.Math.*;

public class Swirl extends AbstractFunction {

    public Swirl(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {
        double r = FunctionUtils.calculateDistance(x, y);

        double newX = x * sin(r * r) - y * cos(r * r);
        double newY = x * cos(r * r) + y * sin(r * r);

        return new Double[]{newX, newY};
    }
}
