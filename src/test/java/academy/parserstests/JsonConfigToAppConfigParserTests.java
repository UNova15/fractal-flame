package academy.parserstests;

import static academy.TestsUtil.*;
import static org.junit.jupiter.api.Assertions.*;

import academy.configservice.parsers.jsonconfig.JsonConfigToAppConfigParser;
import academy.dto.configs.AppConfig;
import academy.dto.configs.json.JsonConfig;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class JsonConfigToAppConfigParserTests {

    @Test
    void parseJsonConfigToAppConfig_giveValidJsonConfig_returnAppConfig() {
        List<Map<String, Double>> affine = List.of(Map.of(
                "a", 1.0,
                "b", 2.0,
                "c", 1.0,
                "d", 0.0,
                "e", -1.0,
                "f", 1.0));
        Map<String, Double> nonLinear = Map.of("sinusoidal", 2.0);
        int width = 120;
        int height = 120;
        long seed = 5;
        int countOfThreads = 4;
        String outputPath = "test.png";
        int iterationsCount = 10000;
        boolean isGammaCorrectionEnabled = true;
        double valueOfGamma = 2.0;
        int symmetryLevel = 1;

        JsonConfig jsonConfig = createTestJsonConfig(
                affine,
                nonLinear,
                iterationsCount,
                seed,
                width,
                height,
                countOfThreads,
                outputPath,
                symmetryLevel,
                isGammaCorrectionEnabled,
                valueOfGamma);

        AppConfig expected = createAppConfig(
                width,
                height,
                seed,
                iterationsCount,
                countOfThreads,
                Path.of(outputPath),
                isGammaCorrectionEnabled,
                valueOfGamma,
                symmetryLevel,
                affine,
                nonLinear);

        JsonConfigToAppConfigParser parser = new JsonConfigToAppConfigParser();
        AppConfig actual = parser.parseJsonConfigToAppConfig(jsonConfig);

        assertEquals(expected, actual);
    }

    @Test
    void parseJsonConfigToAppConfig_giveNonExistNonLinearFunction_throwIllegalArgumentException() {
        List<Map<String, Double>> affine = List.of(Map.of(
                "a", 1.0,
                "b", 2.0,
                "c", 1.0,
                "d", 0.0,
                "e", -1.0,
                "f", 1.0));
        Map<String, Double> nonLinear = Map.of("hearts", 2.0);
        int width = 120;
        int height = 120;
        long seed = 5;
        int countOfThreads = 4;
        String outputPath = "test.png";
        int iterationsCount = 10000;
        boolean isGammaCorrectionEnabled = true;
        double valueOfGamma = 2.0;
        int symmetryLevel = 1;

        JsonConfig jsonConfig = createTestJsonConfig(
                affine,
                nonLinear,
                iterationsCount,
                seed,
                width,
                height,
                countOfThreads,
                outputPath,
                symmetryLevel,
                isGammaCorrectionEnabled,
                valueOfGamma);

        JsonConfigToAppConfigParser parser = new JsonConfigToAppConfigParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parseJsonConfigToAppConfig(jsonConfig));
    }
}
