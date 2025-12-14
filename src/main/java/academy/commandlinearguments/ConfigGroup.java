package academy;

import picocli.CommandLine.Option;
import picocli.CommandLine.ArgGroup;

public class ConfigGroup {
    @ArgGroup(exclusive = false)
    String configPath;

    @Option(
        names = {"--config"},
        description = "Path to config file"
    )
    Config config;
}
