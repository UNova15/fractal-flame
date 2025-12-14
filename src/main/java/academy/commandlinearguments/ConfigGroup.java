package academy.commandlinearguments;

import picocli.CommandLine.Option;
import picocli.CommandLine.ArgGroup;

public class ConfigGroup {
    @ArgGroup(exclusive = false)
    ConfigArguments config;

    @Option(
        names = {"--config"},
        description = "Path to config file",
        required = true
    )
    String configPath;
}
