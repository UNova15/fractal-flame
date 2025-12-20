/*
package academy.validators;

import academy.commandlinearguments.ConfigArguments;
import academy.parsers.functionparsers.AffineFunctionCreator;
import academy.parsers.functionparsers.NonLinearFunctionParser;
import academy.parsers.PathParser;
import java.io.File;
import java.nio.file.Path;
import java.util.Optional;

public class ArgumentsValidator {
    private final static int MIN_COUNT_ITERATIONS = 100;
    private final static int MIN_WIDTH = 120;
    private final static int MIN_HEIGHT = 120;


    public static boolean isValidConfig(ConfigArguments config) {
        return isValidFunctions(config.getFunctions())
            && isValidAffineParams(config.getAffineParams())
            && isValidCountOfThreads(config.getCountOfThreads())
            && isValidHeight(config.getHeight())
            && isValidWidth(config.getWidth())
            && isValidOutputPath(config.getOutputPath())
            && isValidIterationCount(config.getIterationCount());
    }

    public static boolean isValidConfigPath(String configPath) {
        if (!configPath.endsWith(".json")) {
            return false;
        }
        Optional<Path> path = PathParser.parsePath(configPath);

        if (path.isEmpty()) {
            return false;
        }
        File config = new File(configPath);

        return config.exists();
    }

    private static boolean isValidFunctions(String functions) {
        return !NonLinearFunctionParser.parseFunctions(functions).isEmpty();
    }

    private static boolean isValidAffineParams(String affineParams) {
        try {
            AffineFunctionCreator.parseAffineParam(affineParams);
            return true;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException();
        }
    }

    private static boolean isValidOutputPath(String outputPath) {
        Optional<Path> path = PathParser.parsePath(outputPath);
        return path.isPresent();
    }

    private static boolean isValidWidth(int width) {
        return width > MIN_WIDTH;
    }

    private static boolean isValidHeight(int height) {
        return height > MIN_HEIGHT;
    }

    private static boolean isValidIterationCount(int iterationsCount) {
        return iterationsCount > MIN_COUNT_ITERATIONS;
    }

    private static boolean isValidCountOfThreads(int countOfThreads) {
        return countOfThreads >= 1;
    }
}
*/
