package academy.configservice.parsers.cliconfig;

import academy.argumentsparsers.AffineFunctionParser;
import academy.commandlinearguments.ConfigArguments;
import academy.configservice.parsers.ConfigParser;
import academy.dto.configs.AppConfig;
import academy.functions.AffineFunction;
import academy.functions.nonlinearfunctions.AbstractFunction;
import java.nio.file.Path;
import java.util.List;

public class CliConfigParser implements ConfigParser {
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
        Path path = Path.of(arguments.getOutputPath());
        List<AffineFunction> affineFunctions = affineParser.parseFunction(arguments.getAffineParams());
        List<AbstractFunction> nonLinearFunctions =
                nonLinearCreator.createNonLinearFunctionList(arguments.getFunctions());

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
