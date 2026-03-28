package shell.commands;

import java.util.ArrayList;

import shell.Redirection;
import shell.ShellContext;

public class EchoCommand implements BuiltinCommand {
    @Override
    public void runCommand(ArrayList<String> tokens, ShellContext shellContext) {
        int commandSize = tokens.size();
        boolean redirection = false;
        String output="";
        int i = 0;
        for (i = 0; i < commandSize; i++) {
            if (i == 0)
                continue;
            if(tokens.get(i).equals(">") || tokens.get(i).equals("1>")){
                redirection = true;
                break;
            }
            output+=(tokens.get(i).trim());
            if (i < commandSize - 1)
                output+=" ";
        }
        if(redirection){
            Redirection.redirectResult(tokens, i, output);
        }else{
            System.out.println(output);
        }

    }
}
