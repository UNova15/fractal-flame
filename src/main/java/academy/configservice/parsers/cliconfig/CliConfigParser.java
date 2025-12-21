package academy.configservice.parsers.cliconfig;

import academy.argumentsparsers.AffineFunctionParser;
import academy.commandlinearguments.ConfigArguments;
import academy.configservice.parsers.ConfigParser;
import academy.dto.AppConfig;
import academy.argumentsparsers.PathParser;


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

    public AppConfig parse() {

        return new AppConfig(
            arguments.getHeight(),
            arguments.getWidth(),
            arguments.getSeed(),
            arguments.getIterationCount(),
            arguments.getCountOfThreads(),
            PathParser.parsePath(arguments.getOutputPath()).orElseThrow(),
            affineParser.parseAffineParam(arguments.getAffineParams()),
            nonLinearCreator.createNonLinearFunctionList(arguments.getFunctions())
        );
    }
}
