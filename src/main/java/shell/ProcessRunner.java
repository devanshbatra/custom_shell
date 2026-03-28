package shell;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProcessRunner {
    
    public static String run(List<String> commandParts, File file){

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
            if(stdErr!=null && !stdErr.isEmpty()){
                System.out.println(stdErr);
                return null;
            }

            return output;
        }
        catch(IOException | InterruptedException e){
            return e.getMessage();
        }
        catch(Exception e){
            return e.getMessage();
        }

    }

}
