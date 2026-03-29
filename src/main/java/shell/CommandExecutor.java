package shell;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import shell.models.CommandResult;

public class CommandExecutor {
    private ShellContext shellContext;
    private CommandRegistry commandRegistry;

    public CommandExecutor() {
        commandRegistry = new CommandRegistry();
        shellContext = new ShellContext(commandRegistry);
    }

    public void executeCommand(String command) {
        List<String> tokens = CommandParser.parse(command);
        List<String> commandTokens = tokens;

        // check redirection
        int redirectIndex = -1;
        redirectIndex = tokens.indexOf(">");
        String filename = null;
        if (redirectIndex == -1)
            redirectIndex = tokens.indexOf("1>");
        if (redirectIndex != -1) {
            filename = tokens.get(redirectIndex + 1);
            commandTokens = tokens.subList(0, redirectIndex);
        }

        //check error redirection
        int errorRedirectIndex= -1;
        errorRedirectIndex = tokens.indexOf("2>");
        String errorFilename = null;
        if (errorRedirectIndex != -1) {
            errorFilename = tokens.get(errorRedirectIndex + 1);
            commandTokens = tokens.subList(0, errorRedirectIndex);
        }

        String keyword = commandTokens.get(0);
        CommandResult commandResult;

        if (shellContext.getCommandRegistry().isBuiltin(keyword)) {
            commandResult = handleBuiltInCommands(commandTokens);
        } else {
            File file = PathResolver.resolvePath(keyword);
            if (file != null) {
                commandResult = ProcessRunner.run(commandTokens, file);
            } else {
                commandResult = new CommandResult("", command + ": command not found");
            }

        }

        String output = commandResult.getMsg();
        String error = commandResult.getError();
        if(!output.isEmpty()){
            publishMsg(keyword, filename);
        }

        if(!error.isEmpty()){
            publishMsg(error, errorFilename);
        }

    }

    public CommandResult handleBuiltInCommands(List<String> tokens) {
        String command = tokens.get(0);
        return commandRegistry.getCommandRegister().get(command).runCommand(tokens, shellContext);
    }


    public void publishMsg(String msg, String filename){
        if (filename != null) {
            System.out.println(msg+" : "+filename+ "<");
            FileWriter.writeToFile(filename, msg);
        } 
        else {
            if (!msg.endsWith("\n"))
                System.out.println(msg);
            else
                System.out.print(msg);
        }
    }

}
