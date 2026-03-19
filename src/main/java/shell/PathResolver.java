package shell;
import java.io.File;

public class PathResolver {
    
    public static File resolvePath(String filename){

        String path = System.getenv("PATH");
        // System.out.println(path);
        String[] directories = path.split(File.pathSeparator);
        for(String directory: directories){
            File file = new File(directory, filename);
            if(file.exists() && file.canExecute()){
                return file;
            }
        }
        return null;
    }


}
