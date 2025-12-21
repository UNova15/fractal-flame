package academy.validators;

import academy.argumentsparsers.AffineFunctionParser;
import academy.argumentsparsers.NonLinearFunctionParser;
import academy.commandlinearguments.ConfigArguments;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.nio.file.Path;

public class ArgumentsValidator {
    private static final Logger LOGGER = LoggerFactory.getLogger(ArgumentsValidator.class);

    private final static NonLinearFunctionParser nonLinearParser = new NonLinearFunctionParser();
    private final static AffineFunctionParser affineParser = new AffineFunctionParser();
    private final static int MIN_COUNT_ITERATIONS = 100;
    private final static int MIN_WIDTH = 120;
    private final static int MIN_HEIGHT = 120;


    public static boolean isValidArguments(ConfigArguments config) {
        if(config == null){
            return false;
        }

        return isValidFunctions(config.getFunctions())
            && isValidAffineParams(config.getAffineParams())
            && isValidCountOfThreads(config.getCountOfThreads())
            && isValidHeight(config.getHeight())
            && isValidWidth(config.getWidth())
            && isValidOutputPath(config.getOutputPath())
            && isValidIterationCount(config.getIterationCount());
    }

    public static boolean isValidConfigPath(String configPath) {
        if(configPath == null){
            return false;
        }

        if (!configPath.endsWith(".json")) {
            LOGGER.error("Ошибка чтения пути конфига {}", configPath);
            return false;
        }

        try {
            Path path = Path.of(configPath);
            File config = new File(configPath);
        } catch (IllegalArgumentException exception) {
            LOGGER.error("Ошибка чтения пути конфига {}", configPath);
            return false;
        }
        return true;
    }

    private static boolean isValidFunctions(String functions) {
        try {
            nonLinearParser.parseFunction(functions);
            return true;
        } catch (IllegalArgumentException exception) {
            LOGGER.error("Ошибка чтения нелинейной функции {}", functions);
            return false;
        }
    }

    private static boolean isValidAffineParams(String affineParams) {
        try {
            affineParser.parseFunction(affineParams);
            return true;
        } catch (IllegalArgumentException exception) {
            LOGGER.error("Ошибка чтения параметров аффинной функции {}", affineParams);
            return false;
        }
    }

    private static boolean isValidOutputPath(String outputPath) {
        try {
            Path path = Path.of(outputPath);
            return true;
        } catch (IllegalArgumentException exception) {
            LOGGER.error("Ошибка чтения пути конечного файла {}", outputPath);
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
}
