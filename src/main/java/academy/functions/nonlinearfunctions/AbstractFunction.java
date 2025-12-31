package academy.functions.nonlinearfunctions;

import java.util.Map;
import java.util.Objects;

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

    @Override
    public int hashCode() {
        return Objects.hash(weight, probability);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (this == o) {
            return true;
        }

        AbstractFunction function = (AbstractFunction) o;
        return weight == function.weight && probability == function.probability;

    }

    @Override
    public String toString() {
        return "AbstractFunction{" +
            "weight=" + weight +
            ", probability=" + probability +
            '}';
    }

}
