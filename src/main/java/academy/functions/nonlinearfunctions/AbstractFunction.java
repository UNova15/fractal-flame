package academy.functions.nonlinearfunctions;

import java.util.Map;

public abstract class AbstractFunction implements NonLinearFunction {
    private final double weight;
    private double probability;

    public AbstractFunction(double weight) {
        this.weight = weight;
    }

    @Override
    public abstract Double[] apply(double coordinateX, double coordinateY, Map<String, Double> functionArgs);

    public double getWeight() {
        return weight;
    }

    public double getProbability() {
        return probability;
    }

    public void setProbability(double probability) {
        this.probability = probability;
    }
}
