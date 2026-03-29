package shell.commands;

import java.util.ArrayList;
import java.util.List;

import shell.ShellContext;
import shell.models.CommandResult;

public class PwdCommand implements BuiltinCommand {
    @Override
    public CommandResult runCommand(List<String> tokens, ShellContext shellContext) {
        return new CommandResult(
            shellContext.getCurrentDirectory().toAbsolutePath().toString(),
            ""
        );
    }
}
