package shell;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class CommandExecutor {
    private ShellContext shellContext;
    private CommandRegistry commandRegistry;

    public CommandExecutor(){
        commandRegistry = new CommandRegistry();
        shellContext = new ShellContext(commandRegistry);
    }

    public void executeCommand(String command) {
        ArrayList<String> tokens = CommandParser.parse(command);
        String keyword = tokens.get(0);

        if (shellContext.getCommandRegistry().isBuiltin(keyword)) {
            handleBuiltInCommands(tokens);
        } else {
            File file = PathResolver.resolvePath(keyword);
                if(file!=null){
                    ProcessRunner.run(tokens, file);
                }
                else{
                    System.out.println(command + ": command not found");
                }

        }
    }

    public void handleBuiltInCommands(ArrayList<String> tokens) {
        String command = tokens.get(0);
        commandRegistry.getCommandRegister().get(command).runCommand(tokens, shellContext);
    
    }

}
