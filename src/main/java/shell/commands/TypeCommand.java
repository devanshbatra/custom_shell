package shell.commands;

import java.io.File;

import shell.CommandRegistry;
import shell.PathResolver;
import shell.ShellContext;

public class TypeCommand implements BuiltinCommand {
    @Override
    public void runCommand(String[] tokens, ShellContext shellContext) {
        int commandSize = tokens.length;
        if (commandSize >= 2) {
            if (shellContext.getCommandRegistry().isBuiltin(tokens[1])) {
                System.out.println(tokens[1] + " is a shell builtin");
            } else {
                // check if command is an executable file
                File file = PathResolver.resolvePath(tokens[1]);
                if (file != null)
                    System.out.println(tokens[1] + " is " + file.getAbsolutePath());
                else
                    System.out.println(tokens[1] + ": not found");
            }
        } else {
            System.out.println(":not found");
        }
    }
}
