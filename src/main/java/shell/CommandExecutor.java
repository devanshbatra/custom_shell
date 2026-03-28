package shell;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CommandExecutor {
    private ShellContext shellContext;
    private CommandRegistry commandRegistry;

    public CommandExecutor(){
        commandRegistry = new CommandRegistry();
        shellContext = new ShellContext(commandRegistry);
    }

    public void executeCommand(String command) {
        List<String> tokens = CommandParser.parse(command);
        String keyword = tokens.get(0);

        //check redirection
        int redirectIndex = -1;
        redirectIndex = tokens.indexOf(">");
        List<String> commandTokens = tokens;
        String filename = null;
        if(redirectIndex==-1) redirectIndex = tokens.indexOf("1>");
        if(redirectIndex!=-1){
            filename = tokens.get(redirectIndex+1);
            commandTokens = tokens.subList(0, redirectIndex);;
        }

        if (shellContext.getCommandRegistry().isBuiltin(keyword)) {
            String output = handleBuiltInCommands(commandTokens);
            if(filename!=null){
                FileWriter.writeToFile(filename, output);
            }
            else{
                System.out.println(output);
            }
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

    public String handleBuiltInCommands(List<String> tokens) {
        String command = tokens.get(0);
        return commandRegistry.getCommandRegister().get(command).runCommand(tokens, shellContext);
    }

}
