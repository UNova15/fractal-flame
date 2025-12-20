package academy.functions.nonlinearfunctions;

import academy.functions.FunctionUtils;
import java.util.Map;

public class Spherical extends AbstractFunction {

    public Spherical(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {
        double r = FunctionUtils.calculateDistance(x, y);
        double totalMultiplier = 1 / (r * r);

        double newX = totalMultiplier * x;
        double newY = totalMultiplier * y;

        return new Double[]{newX, newY};
    }


}
