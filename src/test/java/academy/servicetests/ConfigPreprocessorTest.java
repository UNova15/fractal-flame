package academy.servicetests;

import static org.junit.jupiter.api.Assertions.*;

import academy.TestsUtil;
import academy.dto.configs.AppConfig;
import academy.fractalgenerator.utils.ConfigPreprocessor;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class ConfigPreprocessorTest {

    @Test
    void normalizationProbabilities_giveNormalizedFunctions_doesntHaveDoAnything() {
        AppConfig config1 = TestsUtil.createAppConfig(
                120,
                120,
                5,
                10000,
                4,
                Path.of(""),
                false,
                0,
                1,
                List.of(Map.of("a", 1.1, "b", 2.3, "c", 2.1, "d", 0.32, "e", 0.56, "f", 0.234)),
                Map.of("linear", 0.5, "sinusoidal", 0.5));

        AppConfig config2 = TestsUtil.createAppConfig(
                120,
                120,
                5,
                10000,
                4,
                Path.of(""),
                false,
                0,
                1,
                List.of(Map.of("a", 1.1, "b", 2.3, "c", 2.1, "d", 0.32, "e", 0.56, "f", 0.234)),
                Map.of("linear", 0.5, "sinusoidal", 0.5));

        for (AbstractFunction function : config2.nonLinearFunctions()) {
            function.setProbability(0.5);
        }

        ConfigPreprocessor preprocessor = new ConfigPreprocessor(config1);
        preprocessor.normalizationProbabilities();

        for (int i = 0; i < config1.nonLinearFunctions().size(); i++) {
            AbstractFunction actual = config1.nonLinearFunctions().get(i);
            AbstractFunction expected = config2.nonLinearFunctions().get(i);
            assertEquals(actual, expected);
        }
    }

    @Test
    void normalizationProbabilities_giveNonNormalizedFunctions_shouldNormalizedFunctions() {
        AppConfig actualConfig = TestsUtil.createAppConfig(
                120,
                120,
                5,
                10000,
                4,
                Path.of(""),
                false,
                0,
                1,
                List.of(Map.of("a", 1.1, "b", 2.3, "c", 2.1, "d", 0.32, "e", 0.56, "f", 0.234)),
                Map.of("linear", 1.0, "sinusoidal", 0.3, "swirl", 3.2, "popcorn", 0.5));

        AppConfig expectedConfig = TestsUtil.createAppConfig(
                120,
                120,
                5,
                10000,
                4,
                Path.of(""),
                false,
                0,
                1,
                List.of(Map.of("a", 1.1, "b", 2.3, "c", 2.1, "d", 0.32, "e", 0.56, "f", 0.234)),
                Map.of("linear", 1.0, "sinusoidal", 0.3, "swirl", 3.2, "popcorn", 0.5));

        ConfigPreprocessor preprocessor = new ConfigPreprocessor(actualConfig);
        preprocessor.normalizationProbabilities();

        List<AbstractFunction> expectedFunctions = expectedConfig.nonLinearFunctions().stream()
                .sorted(Comparator.comparing(f -> f.getClass().getSimpleName()))
                .toList();

        List<AbstractFunction> actualFunctions = actualConfig.nonLinearFunctions().stream()
                .sorted(Comparator.comparing(f -> f.getClass().getSimpleName()))
                .toList();

        expectedFunctions.get(0).setProbability(0.2);
        expectedFunctions.get(1).setProbability(0.1);
        expectedFunctions.get(2).setProbability(0.06);
        expectedFunctions.get(3).setProbability(0.64);

        for (int i = 0; i < actualFunctions.size(); i++) {
            double actual = actualFunctions.get(i).getProbability();
            double expected = expectedFunctions.get(i).getProbability();

            assertEquals(expected, actual);
        }
    }
}
