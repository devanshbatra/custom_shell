package shell.commands;

import shell.ShellContext;

public class EchoCommand implements BuiltinCommand {
    @Override
    public void runCommand(String[] tokens, ShellContext shellContext) {
        int commandSize = tokens.length;
        for (int i = 0; i < commandSize; i++) {
            if (i == 0)
                continue;
            System.out.print(tokens[i]);
            if (i < commandSize - 1)
                System.out.print(" ");
        }
        System.out.println("");
    }
}
