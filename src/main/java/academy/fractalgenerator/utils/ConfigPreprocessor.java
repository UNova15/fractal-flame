package academy.fractalgenerator.utils;

import academy.dto.configs.AppConfig;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.util.List;

public class ConfigPreprocessor {
    private final List<AbstractFunction> nonLinearFunctions;

    public ConfigPreprocessor(AppConfig config) {
        this.nonLinearFunctions = config.nonLinearFunctions();
    }

    public void normalizationProbabilities() {
        double sumProbabilities = nonLinearFunctions.stream()
                .mapToDouble(AbstractFunction::getWeight)
                .sum();

        for (AbstractFunction function : nonLinearFunctions) {
            double probability = function.getWeight() / sumProbabilities;
            function.setProbability(probability);
        }
    }
}
