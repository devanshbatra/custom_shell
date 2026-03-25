package shell.commands;
import java.util.ArrayList;

import shell.ShellContext;
public interface BuiltinCommand {
    public void runCommand(ArrayList<String> tokens, ShellContext shellContext);
}
