package academy.commandlinearguments;

import picocli.CommandLine.ArgGroup;
import picocli.CommandLine.Option;

public class ConfigGroup {
    @ArgGroup(exclusive = false)
    ConfigArguments config;

    @Option(
            names = {"--config"},
            description = "Path to config file",
            required = true)
    String configPath;
}
