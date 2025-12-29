package academy.configservice.parsers.cliconfig;

import academy.argumentsparsers.AffineFunctionParser;
import academy.commandlinearguments.ConfigArguments;
import academy.configservice.parsers.ConfigParser;
import academy.dto.configs.AppConfig;
import academy.functions.AffineFunction;
import academy.functions.nonlinearfunctions.AbstractFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.file.Path;
import java.util.List;

public class CliConfigParser implements ConfigParser {
    private static final Logger LOGGER = LoggerFactory.getLogger(CliConfigParser.class);

    private final ConfigArguments arguments;
    private final AffineFunctionParser affineParser;
    private final NonLinearFunctionCreator nonLinearCreator;

    public CliConfigParser(
        ConfigArguments arguments, AffineFunctionParser affineParser, NonLinearFunctionCreator nonLinearCreator) {
        this.arguments = arguments;
        this.affineParser = affineParser;
        this.nonLinearCreator = nonLinearCreator;
    }

    @Override
    public AppConfig parse() {
        Path path;
        List<AffineFunction> affineFunctions;
        List<AbstractFunction> nonLinearFunctions;

        try {
            path = Path.of(arguments.getOutputPath());
            affineFunctions = affineParser.parseFunction(arguments.getAffineParams());
            nonLinearFunctions =
                nonLinearCreator.createNonLinearFunctionList(arguments.getFunctions());
        } catch (IllegalArgumentException exception) {
            LOGGER.error("Ошибка парсинга аргументов командной строки {}", arguments);
            throw exception;
        }

        return new AppConfig(
            arguments.getHeight(),
            arguments.getWidth(),
            arguments.getSeed(),
            arguments.getIterationCount(),
            arguments.getCountOfThreads(),
            path,
            affineFunctions,
            nonLinearFunctions,
            arguments.isGammaCorrectionEnabled(),
            arguments.getValueOfGamma(),
            arguments.getSymmetryLevel());
    }
}
