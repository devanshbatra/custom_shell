package shell.commands;

import java.util.ArrayList;
import java.util.List;

import shell.ShellContext;
import shell.models.CommandResult;

public class ExitCommand implements BuiltinCommand {
    @Override
    public CommandResult runCommand(List<String> tokens, ShellContext shellContext) {
        System.exit(0);
        return new CommandResult("", "");
    }
}
