import java.io.File;

public class PathResolver {
    
    public static String resolvePath(String filename){

        String path = System.getenv("PATH");
        // System.out.println(path);
        String[] directories = path.split(File.pathSeparator);
        for(String directory: directories){
            File file = new File(directory, filename);
            if(file.exists()){
                return new String(directory+"/"+filename);
            }
        }
        return null;
    }

    public static String isExecutable(String filename){
        String resolvedPath = resolvePath(filename);
        System.out.println("resolved path: "+resolvedPath);
        File file = new File(resolvedPath);
        if(file.canExecute()) return resolvedPath;
        else return null;
    }

}
