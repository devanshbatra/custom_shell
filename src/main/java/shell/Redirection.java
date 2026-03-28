package shell;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

public class Redirection {
    
    public static void redirectResult(ArrayList<String> tokens, int redirectIndex, String output){
        try{
            //get filename
            String filename = tokens.get(redirectIndex+1);
            Path path = Path.of(filename);
    
            Files.writeString(
                path,
                output,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
            );

        }
        catch(IOException e){

        }
        catch(Exception e){

        }


    }

}
