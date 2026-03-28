package shell.commands;
import java.util.ArrayList;
import java.util.List;

import shell.ShellContext;
public interface BuiltinCommand {
    public String runCommand(List<String> tokens, ShellContext shellContext);
}
