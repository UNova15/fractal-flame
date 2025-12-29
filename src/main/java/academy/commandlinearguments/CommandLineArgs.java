package academy.commandlinearguments;

import picocli.CommandLine.ArgGroup;

public class CommandLineArgs {
    @ArgGroup(exclusive = true, multiplicity = "0..1")
    ConfigGroup group;

    public boolean areArgumentsPassed() {
        return group != null;
    }

    public ConfigArguments getConfig() {
        return group.config;
    }

    public String getConfigPath() {
        return group.configPath;
    }
}
