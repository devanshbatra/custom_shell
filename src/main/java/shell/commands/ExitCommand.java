package shell.commands;

import shell.ShellContext;

public class ExitCommand implements BuiltinCommand {
    @Override
    public void runCommand(String[] tokens, ShellContext shellContext) {
        System.exit(0);
    }
}
