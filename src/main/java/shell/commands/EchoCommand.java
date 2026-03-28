package shell.commands;

import java.util.ArrayList;
import java.util.List;

import shell.FileWriter;
import shell.ShellContext;

public class EchoCommand implements BuiltinCommand {
    @Override
    public String runCommand(List<String> tokens, ShellContext shellContext) {
        int commandSize = tokens.size();
        String output="";
        int i = 0;
        for (i = 0; i < commandSize; i++) {
            if (i == 0)
                continue;
            output+=(tokens.get(i).trim());
            if (i < commandSize - 1)
                output+=" ";
        }
        return output;

    }
}
