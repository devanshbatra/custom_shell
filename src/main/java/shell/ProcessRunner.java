package shell;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import shell.models.CommandResult;

public class ProcessRunner {
    
    public static CommandResult run(List<String> commandParts, File file){

        try{
            ProcessBuilder pb = new ProcessBuilder(commandParts);
    
            //to show in output folder
            pb.directory(file.getParentFile());

            // pb.inheritIO();
            //run the process
            Process process = pb.start();
            String output = new String(process.getInputStream().readAllBytes());
            String stdErr = new String(process.getErrorStream().readAllBytes());
    
            //wait the thread till process completes
            process.waitFor();
            if(commandParts.get(0).equals("cat")) System.out.println(">>>>"+stdErr);
            return new CommandResult(output, stdErr);
        }
        catch(IOException | InterruptedException e){
            return new CommandResult("", e.getMessage());
        }
        catch(Exception e){
            return new CommandResult("", e.getMessage());
        }

    }

}
