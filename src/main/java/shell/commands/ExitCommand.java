package shell.commands;

import java.util.ArrayList;

import shell.ShellContext;

public class ExitCommand implements BuiltinCommand {
    @Override
    public void runCommand(ArrayList<String> tokens, ShellContext shellContext) {
        System.exit(0);
    }
}
