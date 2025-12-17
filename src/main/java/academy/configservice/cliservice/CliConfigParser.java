package academy.configservice.cliservice;

import academy.FractalFunction;
import academy.FractalFunctionCreator;
import academy.NonLinearFunctionTypes;
import academy.ProbabilityNormalizer;
import academy.commandlinearguments.ConfigArguments;
import academy.configservice.Parser;
import academy.dto.AffineFunction;
import academy.dto.Config;
import academy.parsers.AffineParser;
import academy.parsers.FunctionParser;
import academy.parsers.PathParser;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class CliConfigParser implements Parser {
    private final ConfigArguments arguments;

    public CliConfigParser(ConfigArguments arguments) {
        this.arguments = arguments;
    }

    public Config parse() {
        Map<NonLinearFunctionTypes, Double> nonLinearFunctions = FunctionParser.parseFunctions(arguments.getFunctions());
        ProbabilityNormalizer.normalizationProbabilitiesNonLinearFunctions(nonLinearFunctions);
        ArrayList<AffineFunction> affineFunctions = AffineParser.parseAffineParam(arguments.getAffineParams());

        List<FractalFunction> fractalFunctions = FractalFunctionCreator.createFractalFunctions(affineFunctions, nonLinearFunctions);

        Path path = PathParser.parsePath(arguments.getOutputPath()).orElseThrow();

        return new Config(
            arguments.getHeight(),
            arguments.getWidth(),
            arguments.getSeed(),
            arguments.getIterationCount(),
            arguments.getCountOfThreads(),
            path,
            fractalFunctions
        );
    }
}
