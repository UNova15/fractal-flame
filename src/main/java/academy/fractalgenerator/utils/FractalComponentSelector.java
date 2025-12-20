package academy.fractalgenerator.utils;

import academy.functions.AffineFunction;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.util.List;
import java.util.Random;

public class FractalComponentSelector {
    private final int LOWER_VALUE = -1;
    private final int UPPER_VALUE = 1;
    private final Random randomGenerator;

    public FractalComponentSelector(long seed) {
        this.randomGenerator = new Random(seed);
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

    public double[] selectStartCoordinates() {
        double currentX = randomGenerator.nextDouble(LOWER_VALUE, UPPER_VALUE);
        double currentY = randomGenerator.nextDouble(LOWER_VALUE, UPPER_VALUE);

        return new double[]{currentX, currentY};
    }

    public double selectStartColor(){
        return randomGenerator.nextDouble(0,1);
    }
}
