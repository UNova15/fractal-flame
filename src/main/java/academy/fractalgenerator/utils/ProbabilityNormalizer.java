package academy.fractalgenerator.utils;

import academy.functions.nonlinearfunctions.AbstractFunction;
import java.util.List;

public class ProbabilityNormalizer {

    public static void normalizationProbabilities(List<AbstractFunction> nonLinearFunctions) {
        double sumProbabilities = nonLinearFunctions.stream()
                .mapToDouble(AbstractFunction::getWeight)
                .sum();

        for (AbstractFunction function : nonLinearFunctions) {
            double probability = function.getWeight() / sumProbabilities;
            function.setProbability(probability);
        }
    }
}
