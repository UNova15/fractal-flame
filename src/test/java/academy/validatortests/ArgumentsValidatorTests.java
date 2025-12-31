package academy.validatortests;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import academy.TestsUtil;
import academy.dto.configs.AppConfig;
import academy.functions.nonlinearfunctions.AbstractFunction;
import academy.validators.ArgumentsValidator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class ArgumentsValidatorTests {

    @TempDir
    Path path;

    AppConfig createTestConfigArguments(
            int width,
            int height,
            int iterationCount,
            int countOfThreads,
            Path path,
            int symmetryLevel,
            Map<String, Double> functions) {
        AppConfig config = mock(AppConfig.class);
        List<AbstractFunction> nonLinearFunctions = TestsUtil.createNonLinearFunction(functions);

        when(config.width()).thenReturn(width);
        when(config.height()).thenReturn(height);
        when(config.iterationsCount()).thenReturn(iterationCount);
        when(config.countOfThreads()).thenReturn(countOfThreads);
        when(config.symmetryLevel()).thenReturn(symmetryLevel);
        when(config.outputPath()).thenReturn(path);
        when(config.nonLinearFunctions()).thenReturn(nonLinearFunctions);

        return config;
    }

    @Test
    void isValidArguments_giveValidArguments_returnTrue() {
        AppConfig arguments =
                createTestConfigArguments(120, 120, 2500, 4, Path.of("test.png"), 0, Map.of("sinusoidal", 1.0));

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertTrue(actual);
    }

    @Test
    void isValidArguments_giveInvalidWidthArgument_returnFalse() {
        AppConfig arguments =
                createTestConfigArguments(100, 120, 2500, 4, Path.of("test.png"), 0, Map.of("sinusoidal", 1.0));

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidHeightArgument_returnFalse() {
        AppConfig arguments =
                createTestConfigArguments(120, -120, 2500, 4, Path.of("test.png"), 0, Map.of("sinusoidal", 1.0));
        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidFunctionWeights_returnFalse() {
        AppConfig arguments = createTestConfigArguments(
                120, -120, 2500, 4, Path.of("test.png"), 0, Map.of("sinusoidal", 0.2, "popcorn", 0.2));
        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveZeroFunctionWeights_returnFalse() {
        AppConfig arguments = createTestConfigArguments(
                120, -120, 2500, 4, Path.of("test.png"), 0, Map.of("sinusoidal", 0.0, "popcorn", 0.0));
        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidIterationCountArgument_returnFalse() {
        AppConfig arguments =
                createTestConfigArguments(120, 120, 10, 4, Path.of("test.png"), 0, Map.of("sinusoidal", 1.0));

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveNonExistentOutPath_returnFalse() {
        AppConfig arguments =
                createTestConfigArguments(120, 120, 10, 4, Path.of("C:\\ABCSD"), 0, Map.of("sinusoidal", 1.0));

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidOutFilePath_returnFalse() {
        AppConfig arguments =
                createTestConfigArguments(120, 120, 10, 4, Path.of("/ABCSD"), 0, Map.of("sinusoidal", 1.0));

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidCountOfThreads_returnFalse() {
        AppConfig arguments =
                createTestConfigArguments(120, 120, 10, -4, Path.of("/ABCSD"), 0, Map.of("sinusoidal", 1.0));

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidSymmetryLevel_returnFalse() {
        AppConfig arguments =
                createTestConfigArguments(120, 120, 10, 4, Path.of("/ABCSD"), -2, Map.of("sinusoidal", 1.0));

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidConfigPath_giveValidConfigPath_returnTrue() throws IOException {
        String configFileName = "config.json";
        Path configPath = path.resolve(configFileName);
        String content = "{}";

        Files.writeString(configPath, content);

        boolean actual = ArgumentsValidator.isValidConfigPath(configPath.toString());

        assertTrue(actual);
    }

    @Test
    void isValidConfigPath_giveInvalidConfigPath_returnTrue() throws IOException {
        String configFileName = "config";
        Path configPath = path.resolve(configFileName);
        String content = "{}";

        Files.writeString(configPath, content);

        boolean actual = ArgumentsValidator.isValidConfigPath(configPath.toString());

        assertFalse(actual);
    }

    @Test
    void isValidConfigPath_giveNonExistConfigFile_returnTrue() {
        String configPath = path.toString();

        boolean actual = ArgumentsValidator.isValidConfigPath(configPath);

        assertFalse(actual);
    }
}
