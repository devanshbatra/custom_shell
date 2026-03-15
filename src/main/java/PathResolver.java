import java.io.File;

public class PathResolver {
    
    public static boolean resolvePath(String filename){

        String path = System.getenv("PATH");
        // System.out.println(path);
        String[] directories = path.split(File.pathSeparator);
        boolean foundExecutable = false;
        for(String directory: directories){
            File file = new File(directory, filename);
            if(file.exists() && file.canExecute()){
                System.out.println(filename+" is "+directory+"\\"+filename);
                foundExecutable = true;
                break;
            }
        }

        return foundExecutable;

    }


}
