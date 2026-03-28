package shell.commands;

import java.util.ArrayList;
import java.util.List;

import shell.ShellContext;

public class PwdCommand implements BuiltinCommand {
    @Override
    public String runCommand(List<String> tokens, ShellContext shellContext) {
        return shellContext.getCurrentDirectory().toAbsolutePath().toString();
    }
}
