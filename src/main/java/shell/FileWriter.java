package shell;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class FileWriter {
    
    public static void writeToFile(String filename, String output, boolean append){
        try{
            Path path = Path.of(filename);
            
            OpenOption[] openOptions = append ?
            new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.APPEND}:
            new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};

            Files.writeString(
                path,
                output,
                openOptions
            );

        }
        catch(IOException e){
            e.printStackTrace();
        }
        catch(Exception e){
            e.printStackTrace();
        }


    }

}
