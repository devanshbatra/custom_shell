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
        for(int i=0; i<n; i++){
            output += ((i+1)+" "+history.get(i)+"\n");
        }

        return new CommandResult(output, "");
    }
}
