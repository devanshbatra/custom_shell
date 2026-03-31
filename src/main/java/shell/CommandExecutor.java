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
    private HistoryManager historyManager;

    public CommandExecutor(CommandRegistry commandRegistry, HistoryManager historyManager) {
        this.commandRegistry = commandRegistry;
        this.historyManager = historyManager;
        shellContext = new ShellContext(commandRegistry, historyManager);
    }

    public void executeCommand(String command) {
        List<String> tokens = CommandParser.parse(command);
        historyManager.addtoHistory(tokens);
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

        //check append redirection
        boolean appendOutput = false;
        int appendOutputIndex = -1;
        appendOutputIndex = tokens.indexOf(">>");
        if(appendOutputIndex==-1) appendOutputIndex = tokens.indexOf("1>>");
        if(appendOutputIndex!=-1){
            appendOutput = true;
            filename = tokens.get(appendOutputIndex+1);
            commandTokens = tokens.subList(0, appendOutputIndex);
        }

        int appendErrorIndex = -1;
        boolean appendError = false;
        appendErrorIndex = tokens.indexOf("2>>");
        if(appendErrorIndex!=-1){
            appendError = true;
            errorFilename = tokens.get(appendErrorIndex+1);
            commandTokens = tokens.subList(0, appendErrorIndex);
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
        
        publishMsg(output, filename, appendOutput);
        publishMsg(error, errorFilename, appendError);

    }

    public CommandResult handleBuiltInCommands(List<String> tokens) {
        String command = tokens.get(0);
        return commandRegistry.getCommandRegister().get(command).runCommand(tokens, shellContext);
    }


    public void publishMsg(String msg, String filename, boolean append){
        if (filename != null) {
            FileWriter.writeToFile(filename, msg, append);
        } 
        else if(!msg.isEmpty()) {
            if (!msg.endsWith("\n"))
                System.out.println(msg);
            else
                System.out.print(msg);
        }
    }

}
