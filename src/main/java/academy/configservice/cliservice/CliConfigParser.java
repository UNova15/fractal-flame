package academy.configservice.cliservice;

import academy.commandlinearguments.ConfigArguments;
import academy.configservice.Parser;
import academy.dto.Config;
import academy.parsers.AffineParser;
import academy.parsers.FunctionParser;
import academy.parsers.PathParser;


public class CliConfigParser implements Parser {
    private ConfigArguments arguments;
    public CliConfigParser(ConfigArguments arguments){
        this.arguments = arguments;
    }

    public Config parse(){
        return new Config(
            arguments.getHeight(),
            arguments.getWidth(),
            arguments.getSeed(),
            arguments.getIterationCount(),
            PathParser.parsePath(arguments.getOutputPath()).orElseThrow(),
            arguments.getCountOfThreads(),
            AffineParser.parseAffineParam(arguments.getAffineParams()),
            FunctionParser.parseFunctions(arguments.getFunctions())
        );
    }
}
