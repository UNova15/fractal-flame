package academy;

import picocli.CommandLine.ArgGroup;

public class CommandLineArgs {
    @ArgGroup(exclusive = true,multiplicity = "1")
    ConfigGroup group;
}
