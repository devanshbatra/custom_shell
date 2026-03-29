package shell.commands;
import java.util.ArrayList;
import java.util.List;

import shell.ShellContext;
import shell.models.CommandResult;
public interface BuiltinCommand {
    public CommandResult runCommand(List<String> tokens, ShellContext shellContext);
}
