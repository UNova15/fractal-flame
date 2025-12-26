package academy.commandlinearguments;

import picocli.CommandLine.ArgGroup;

public class CommandLineArgs {
    @ArgGroup(exclusive = true, multiplicity = "0..1")
    ConfigGroup group;

    public boolean configIsPresent() {
        return group.config != null;
    }

    public boolean areParametersPassed() {
        return group != null;
    }

    public boolean configPathIsPresent() {
        return group.configPath != null && !group.configPath.isBlank();
    }

    public ConfigArguments getConfig() {
        return group.config;
    }

    public String getConfigPath() {
        return group.configPath;
    }
}
