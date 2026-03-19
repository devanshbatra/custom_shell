package shell.commands;

import shell.ShellContext;

public class PwdCommand implements BuiltinCommand {
    @Override
    public void runCommand(String[] tokens, ShellContext shellContext) {
        System.out.println(shellContext.getCurrentDirectory().toAbsolutePath());
    }
}
