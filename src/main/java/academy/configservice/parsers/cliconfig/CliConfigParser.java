package academy.configservice.parsers.cliconfig;

import academy.argumentsparsers.AffineFunctionParser;
import academy.commandlinearguments.ConfigArguments;
import academy.configservice.parsers.ConfigParser;
import academy.dto.configs.AppConfig;
import java.nio.file.Path;

public class CliConfigParser implements ConfigParser {
    private final ConfigArguments arguments;
    private final AffineFunctionParser affineParser;
    private final NonLinearFunctionCreator nonLinearCreator;

    public CliConfigParser(ConfigArguments arguments,
                           AffineFunctionParser affineParser,
                           NonLinearFunctionCreator nonLinearCreator) {
        this.arguments = arguments;
        this.affineParser = affineParser;
        this.nonLinearCreator = nonLinearCreator;
    }

    @Override
    public AppConfig parse() {
        Path path = Path.of(arguments.getOutputPath());

        return new AppConfig(
            arguments.getHeight(),
            arguments.getWidth(),
            arguments.getSeed(),
            arguments.getIterationCount(),
            arguments.getCountOfThreads(),
            path,
            affineParser.parseFunction(arguments.getAffineParams()),
            nonLinearCreator.createNonLinearFunctionList(arguments.getFunctions()),
            arguments.isGammaCorrectionEnabled(),
            arguments.getValueOfGamma()
        );
    }
}
