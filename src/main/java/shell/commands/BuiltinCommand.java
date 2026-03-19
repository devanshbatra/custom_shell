package shell.commands;
import shell.ShellContext;
public interface BuiltinCommand {
    public void runCommand(String[] tokens, ShellContext shellContext);
}
