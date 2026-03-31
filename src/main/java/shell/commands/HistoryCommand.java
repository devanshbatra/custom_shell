package shell.commands;

import java.util.List;

import shell.HistoryManager;
import shell.ShellContext;
import shell.models.CommandResult;

public class HistoryCommand implements BuiltinCommand {
    @Override
    public CommandResult runCommand(List<String> tokens, ShellContext shellContext) {
        HistoryManager manager = shellContext.getHistoryManager();
        List<String> history = manager.getHistory();
        String output = "";
        int n = history.size();
        int limit = n;
        try{
            if(tokens.size()>1){
                limit = Integer.parseInt(tokens.get(1));
            }
        }
        catch(NumberFormatException e){
            System.out.println("invalid input: History expects a number argument");
        }

        for(int i=Math.max(0, n-limit-1); i<n; i++){
            output += ((i+1)+" "+history.get(i)+"\n");
        }

        return new CommandResult(output, "");
    }
}
