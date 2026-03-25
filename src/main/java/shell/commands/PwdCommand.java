package shell.commands;

import java.util.ArrayList;

import shell.ShellContext;

public class PwdCommand implements BuiltinCommand {
    @Override
    public void runCommand(ArrayList<String> tokens, ShellContext shellContext) {
        System.out.println(shellContext.getCurrentDirectory().toAbsolutePath());
    }
}
