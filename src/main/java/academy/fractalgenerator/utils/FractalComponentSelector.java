package academy.fractalgenerator.utils;

import academy.functions.AffineFunction;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.util.List;
import java.util.SplittableRandom;

public class FractalComponentSelector {
    private final SplittableRandom randomGenerator;

    public FractalComponentSelector(SplittableRandom random) {
        this.randomGenerator = random;
    }

    public AffineFunction selectAffineFunction(List<AffineFunction> affineFunctions) {
        int index = randomGenerator.nextInt(affineFunctions.size());
        return affineFunctions.get(index);
    }

    public AbstractFunction selectNonLinearFunction(List<AbstractFunction> abstractFunctions) {
        double probability = randomGenerator.nextDouble();

        double sumOfProbabilities = 0;

        for (AbstractFunction function : abstractFunctions) {
            sumOfProbabilities += function.getProbability();

            if (probability <= sumOfProbabilities) {
                return function;
            }
        }
        return abstractFunctions.getLast();
    }

    public double selectStartCoordinates() {
        return randomGenerator.nextDouble(-1, 1);
    }

    public double selectStartColor() {
        return randomGenerator.nextDouble(0, 1);
    }
}
