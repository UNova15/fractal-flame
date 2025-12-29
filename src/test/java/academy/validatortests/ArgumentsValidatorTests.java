package academy.validatortests;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import academy.dto.configs.AppConfig;
import academy.validators.ArgumentsValidator;
import org.junit.jupiter.api.Test;
import java.nio.file.Path;

public class ArgumentsValidatorTests {

    AppConfig createTestConfigArguments(int width, int height, int iterationCount,
                                        int countOfThreads, Path path, int symmetryLevel) {
        AppConfig config = mock(AppConfig.class);

        when(config.width()).thenReturn(width);
        when(config.height()).thenReturn(height);
        when(config.iterationsCount()).thenReturn(iterationCount);
        when(config.countOfThreads()).thenReturn(countOfThreads);
        when(config.symmetryLevel()).thenReturn(symmetryLevel);
        when(config.outputPath()).thenReturn(path);

        return config;
    }


    @Test
    void isValidArguments_giveValidArguments_returnTrue() {
        AppConfig arguments = createTestConfigArguments(120, 120, 2500, 4, Path.of("test.png"), 0);

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertTrue(actual);
    }

    @Test
    void isValidArguments_giveInvalidWidthArgument_returnFalse() {
        AppConfig arguments = createTestConfigArguments(100, 120, 2500, 4, Path.of("test.png"), 0);

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidHeightArgument_returnFalse() {
        AppConfig arguments = createTestConfigArguments(120, -120, 2500, 4, Path.of("test.png"), 0);
        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidIterationCountArgument_returnFalse() {
        AppConfig arguments = createTestConfigArguments(120, 120, 10, 4, Path.of("test.png"), 0);

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveNonExistentOutPath_returnFalse() {
        AppConfig arguments = createTestConfigArguments(120, 120, 10, 4, Path.of("C:\\ABCSD"), 0);

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidOutFilePath_returnFalse() {
        AppConfig arguments = createTestConfigArguments(120, 120, 10, 4, Path.of("/ABCSD"), 0);

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidCountOfThreads_returnFalse() {
        AppConfig arguments = createTestConfigArguments(120, 120, 10, -4, Path.of("/ABCSD"), 0);

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }

    @Test
    void isValidArguments_giveInvalidSymmetryLevel_returnFalse() {
        AppConfig arguments = createTestConfigArguments(120, 120, 10, 4, Path.of("/ABCSD"), -2);

        boolean actual = ArgumentsValidator.isValidArguments(arguments);

        assertFalse(actual);
    }
}
