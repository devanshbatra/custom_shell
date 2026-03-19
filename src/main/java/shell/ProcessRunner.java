package shell;
import java.io.File;
import java.io.IOException;

public class ProcessRunner {
    
    public static void run(String[] commandParts, File file){

        try{
            ProcessBuilder pb = new ProcessBuilder(commandParts);
    
            //to show in output folder
            pb.directory(file.getParentFile());

            pb.inheritIO();
            //run the process
            Process process = pb.start();
    
            //wait the thread till process completes
            process.waitFor();

        }
        catch(IOException | InterruptedException e){
            e.printStackTrace();
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }

}
