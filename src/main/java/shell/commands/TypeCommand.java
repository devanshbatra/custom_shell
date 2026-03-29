package shell.commands;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import shell.CommandRegistry;
import shell.PathResolver;
import shell.ShellContext;
import shell.models.CommandResult;

public class TypeCommand implements BuiltinCommand {
    @Override
    public CommandResult runCommand(List<String> tokens, ShellContext shellContext) {
        int commandSize = tokens.size();
        if (commandSize >= 2) {
            if (shellContext.getCommandRegistry().isBuiltin(tokens.get(1))) {
                return new CommandResult(tokens.get(1) + " is a shell builtin", "");
            } else {
                // check if command is an executable file
                File file = PathResolver.resolvePath(tokens.get(1));
                if (file != null)
                    return new CommandResult(tokens.get(1) + " is " + file.getAbsolutePath(), "");
                else
                    return new CommandResult("", tokens.get(1) + ": not found");
            }
        } else {
            return new CommandResult("", ":not found");
        }
    }
}
