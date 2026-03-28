package shell.commands;

import java.util.ArrayList;
import java.util.List;

import shell.ShellContext;

public class ExitCommand implements BuiltinCommand {
    @Override
    public String runCommand(List<String> tokens, ShellContext shellContext) {
        System.exit(0);
        return null;
    }
}
