package academy.functions.nonlinearfunctions;

import academy.functions.FunctionUtils;
import java.util.Map;

public class Horseshoe extends AbstractFunction {

    public Horseshoe(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {
        double totalMultiplier = 1 / FunctionUtils.calculateDistance(x, y);

        double newX = totalMultiplier * (x - y) * (x + y);
        double newY = totalMultiplier * (2 * x * y);

        return new Double[]{newX, newY};
    }

}
