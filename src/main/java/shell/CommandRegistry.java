package shell;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import shell.commands.BuiltinCommand;
import shell.commands.CdCommand;
import shell.commands.EchoCommand;
import shell.commands.ExitCommand;
import shell.commands.HistoryCommand;
import shell.commands.PwdCommand;
import shell.commands.TypeCommand;

public class CommandRegistry{
    private HashMap<String, BuiltinCommand> commandRegister;

    public CommandRegistry(){
        commandRegister = new HashMap<>();
        commandRegister.put("exit", new ExitCommand());
        commandRegister.put("echo", new EchoCommand());
        commandRegister.put("type", new TypeCommand());
        commandRegister.put("pwd", new PwdCommand());
        commandRegister.put("cd", new CdCommand());
        commandRegister.put("history", new HistoryCommand());
    }

    public HashMap<String, BuiltinCommand> getCommandRegister(){
        return commandRegister;
    }

    public boolean isBuiltin(String key){
        return commandRegister.containsKey(key);
    }

}
