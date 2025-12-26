package academy.functions.nonlinearfunctions;

import java.util.Map;

public class LinearFunction extends AbstractFunction {

    public LinearFunction(double weight) {
        super(weight);
    }

    @Override
    public Double[] apply(double x, double y, Map<String, Double> functionArgs) {
        return new Double[] {x, y};
    }
}
