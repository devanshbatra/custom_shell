package shell.commands;

import java.util.ArrayList;

import shell.ShellContext;

public class EchoCommand implements BuiltinCommand {
    @Override
    public void runCommand(ArrayList<String> tokens, ShellContext shellContext) {
        int commandSize = tokens.size();
        for (int i = 0; i < commandSize; i++) {
            if (i == 0)
                continue;
            System.out.print(tokens.get(i).trim());
            if (i < commandSize - 1)
                System.out.print(" ");
        }
        System.out.println("");
    }
}
