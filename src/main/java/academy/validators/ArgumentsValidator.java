package academy.validators;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import academy.dto.configs.AppConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArgumentsValidator {
    private static final Logger LOGGER = LoggerFactory.getLogger(ArgumentsValidator.class);

    private static final int MIN_COUNT_ITERATIONS = 100;
    private static final int MIN_WIDTH = 120;
    private static final int MIN_HEIGHT = 120;

    public static boolean isValidArguments(AppConfig config) {
        if (config == null) {
            return false;
        }

        return isValidCountOfThreads(config.countOfThreads())
            && isValidHeight(config.height())
            && isValidWidth(config.width())
            && isValidOutputPath(config.outputPath())
            && isValidIterationCount(config.iterationsCount())
            && isValidSymmetryLevel(config.symmetryLevel());
    }

    public static boolean isValidConfigPath(String configPath) {
        if (configPath == null) {
            return false;
        }

        if (!configPath.endsWith(".json")) {
            LOGGER.error("Ошибка чтения пути конфига {}", configPath);
            return false;
        }

        try {
            Path path = Path.of(configPath);
            path.toFile();
        } catch (IllegalArgumentException exception) {
            LOGGER.error("Ошибка чтения пути конфига {}", configPath);
            return false;
        }
        return true;
    }

    private static boolean isValidOutputPath(Path path) {
        try {
            Files.createFile(path);
            Files.delete(path);
            return true;
        } catch (FileAlreadyExistsException exception) {
            LOGGER.warn("Файл по данному пути уже существует {}", path);
            return Files.isWritable(path) && !Files.isDirectory(path);
        } catch (IOException exception) {
            LOGGER.error("Ошибка чтения пути файла {}", path);
            return false;
        }
    }

    private static boolean isValidWidth(int width) {
        if (width < MIN_WIDTH) {
            LOGGER.error("Ошибка чтения ширины изображения {}", width);
            return false;
        }
        return true;
    }

    private static boolean isValidHeight(int height) {
        if (height < MIN_HEIGHT) {
            LOGGER.error("Ошибка чтения высоты изображения {}", height);
            return false;
        }
        return true;
    }

    private static boolean isValidIterationCount(int iterationsCount) {
        if (iterationsCount < MIN_COUNT_ITERATIONS) {
            LOGGER.error("Ошибка чтения количества итераций {}", iterationsCount);
            return false;
        }
        return true;
    }

    private static boolean isValidCountOfThreads(int countOfThreads) {
        if (countOfThreads < 1) {
            LOGGER.error("Ошибка чтения количества потоков {}", countOfThreads);
            return false;
        }
        return true;
    }

    private static boolean isValidSymmetryLevel(int symmetryLevel) {
        return symmetryLevel >= 0;
    }
}
